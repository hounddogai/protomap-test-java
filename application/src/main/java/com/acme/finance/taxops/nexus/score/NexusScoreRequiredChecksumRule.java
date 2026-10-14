package com.acme.finance.taxops.nexus.score;

import java.util.ArrayList;
import java.util.List;

public record NexusScoreRequiredChecksumRule(String message) implements NexusScoreRule {
    @Override
    public List<String> check(NexusScore item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
