package com.acme.finance.taxops.taxreturn.audit;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnCheckpointRevisionRangeRule(int min, int max) implements TaxReturnCheckpointRule {
    @Override
    public List<String> check(TaxReturnCheckpoint item) {
        int value = item.getRevision();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("revision %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
