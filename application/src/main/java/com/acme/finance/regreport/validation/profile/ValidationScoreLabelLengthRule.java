package com.acme.finance.regreport.validation.profile;

import java.util.ArrayList;
import java.util.List;

public record ValidationScoreLabelLengthRule(int maxLength) implements ValidationScoreRule {
    @Override
    public List<String> check(ValidationScore item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
