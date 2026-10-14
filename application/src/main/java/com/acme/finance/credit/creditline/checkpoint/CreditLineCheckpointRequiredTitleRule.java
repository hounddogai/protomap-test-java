package com.acme.finance.credit.creditline.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record CreditLineCheckpointRequiredTitleRule(String message) implements CreditLineCheckpointRule {
    @Override
    public List<String> check(CreditLineCheckpoint item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
