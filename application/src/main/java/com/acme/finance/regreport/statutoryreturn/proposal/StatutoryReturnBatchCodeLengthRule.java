package com.acme.finance.regreport.statutoryreturn.proposal;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnBatchCodeLengthRule(int maxLength) implements StatutoryReturnBatchRule {
    @Override
    public List<String> check(StatutoryReturnBatch item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
