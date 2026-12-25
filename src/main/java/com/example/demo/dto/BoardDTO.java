package com.example.demo.dto;

import com.example.demo.entity.BoardEntity;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Getter
@Setter
@ToString
public class BoardDTO {
    private Long id;
    private String boardWriter;
    private String boardPass;
    private String boardTitle;
    private String boardContents;
    private int boardHits;
    private String boardCreateAt;

    private String dateFormat(LocalDateTime date) {
        if (date == null)
            return null;

        return date.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
    }

    public static BoardDTO toBoardDTO(BoardEntity boardEntity) {
    BoardDTO boardDTO = new BoardDTO();
    boardDTO.setId(boardDTO.getId());
    boardDTO.setBoardWriter(boardDTO.getBoardWriter());
    boardDTO.setBoardTitle(boardDTO.getBoardTitle());
    boardDTO.setBoardPass(boardDTO.getBoardPass());
    boardDTO.setBoardContents(boardDTO.getBoardContents());
    boardDTO.setBoardHits(boardDTO.getBoardHits());
    boardDTO.setBoardCreateAt(boardDTO.dateFormat(boardEntity.getCreatedAt()));

    return boardDTO;

    }
}

