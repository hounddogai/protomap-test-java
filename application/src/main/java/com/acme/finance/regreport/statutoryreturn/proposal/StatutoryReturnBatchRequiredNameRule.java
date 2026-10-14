package com.acme.finance.regreport.statutoryreturn.proposal;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnBatchRequiredNameRule(String message) implements StatutoryReturnBatchRule {
    @Override
    public List<String> check(StatutoryReturnBatch item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
