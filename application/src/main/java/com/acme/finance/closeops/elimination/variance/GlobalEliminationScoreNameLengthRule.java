package com.acme.finance.closeops.elimination.variance;

import java.util.ArrayList;
import java.util.List;

public record GlobalEliminationScoreNameLengthRule(int maxLength) implements GlobalEliminationScoreRule {
    @Override
    public List<String> check(GlobalEliminationScore item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
