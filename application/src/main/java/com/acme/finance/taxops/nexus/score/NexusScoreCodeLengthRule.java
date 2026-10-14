package com.acme.finance.taxops.nexus.score;

import java.util.ArrayList;
import java.util.List;

public record NexusScoreCodeLengthRule(int maxLength) implements NexusScoreRule {
    @Override
    public List<String> check(NexusScore item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
