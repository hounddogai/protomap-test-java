package com.acme.finance.regreport.statutoryreturn.score;

import java.util.ArrayList;
import java.util.List;

public record LegacyStatutoryReturnScoreLabelLengthRule(int maxLength) implements LegacyStatutoryReturnScoreRule {
    @Override
    public List<String> check(LegacyStatutoryReturnScore item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
