package com.acme.finance.closeops.elimination.claim;

import java.util.ArrayList;
import java.util.List;

public record DefaultEliminationVarianceTitleLengthRule(int maxLength) implements DefaultEliminationVarianceRule {
    @Override
    public List<String> check(DefaultEliminationVariance item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
