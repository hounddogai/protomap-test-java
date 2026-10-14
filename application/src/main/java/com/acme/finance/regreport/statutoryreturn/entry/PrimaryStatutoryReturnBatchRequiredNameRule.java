package com.acme.finance.regreport.statutoryreturn.entry;

import java.util.ArrayList;
import java.util.List;

public record PrimaryStatutoryReturnBatchRequiredNameRule(String message) implements PrimaryStatutoryReturnBatchRule {
    @Override
    public List<String> check(PrimaryStatutoryReturnBatch item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
