package com.acme.finance.taxops.taxreturn.audit;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnCheckpointNameLengthRule(int maxLength) implements TaxReturnCheckpointRule {
    @Override
    public List<String> check(TaxReturnCheckpoint item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
