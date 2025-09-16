package com.du.mybatis0916.controller;

import com.du.mybatis0916.dao.BoardMapper;
import com.du.mybatis0916.model.Board;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class BoardController {

    private final BoardMapper boardMapper;

    public BoardController(BoardMapper boardMapper) { this.boardMapper = boardMapper; }

    @GetMapping("/index")
    public String index() {
        List<Board> boards = boardMapper.findAll();
        for (Board board : boards) {
            System.out.println(board);
        }
        return "index";
    }


}
