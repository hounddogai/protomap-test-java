package com.acme.finance.regreport.filing.manualfilingcheckpoint;

import java.util.ArrayList;
import java.util.List;

public record StrictFilingCheckpointRequiredTitleRule(String message) implements StrictFilingCheckpointRule {
    @Override
    public List<String> check(StrictFilingCheckpoint item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
