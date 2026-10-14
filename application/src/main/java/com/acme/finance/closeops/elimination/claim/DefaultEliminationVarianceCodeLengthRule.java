package com.acme.finance.closeops.elimination.claim;

import java.util.ArrayList;
import java.util.List;

public record DefaultEliminationVarianceCodeLengthRule(int maxLength) implements DefaultEliminationVarianceRule {
    @Override
    public List<String> check(DefaultEliminationVariance item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
