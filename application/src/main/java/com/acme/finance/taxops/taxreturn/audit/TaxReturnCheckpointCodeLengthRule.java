package com.acme.finance.taxops.taxreturn.audit;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnCheckpointCodeLengthRule(int maxLength) implements TaxReturnCheckpointRule {
    @Override
    public List<String> check(TaxReturnCheckpoint item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
