package com.acme.finance.closeops.elimination.variance;

import java.util.ArrayList;
import java.util.List;

public record GlobalEliminationScoreCodeLengthRule(int maxLength) implements GlobalEliminationScoreRule {
    @Override
    public List<String> check(GlobalEliminationScore item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
