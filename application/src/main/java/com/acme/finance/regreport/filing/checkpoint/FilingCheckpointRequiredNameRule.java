package com.acme.finance.regreport.filing.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record FilingCheckpointRequiredNameRule(String message) implements FilingCheckpointRule {
    @Override
    public List<String> check(FilingCheckpoint item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
