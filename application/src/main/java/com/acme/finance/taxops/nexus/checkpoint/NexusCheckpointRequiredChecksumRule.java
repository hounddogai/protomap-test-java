package com.acme.finance.taxops.nexus.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record NexusCheckpointRequiredChecksumRule(String message) implements NexusCheckpointRule {
    @Override
    public List<String> check(NexusCheckpoint item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
