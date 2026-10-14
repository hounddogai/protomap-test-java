package com.acme.finance.taxops.taxlot.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record TaxLotCheckpointRequiredTitleRule(String message) implements TaxLotCheckpointRule {
    @Override
    public List<String> check(TaxLotCheckpoint item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
