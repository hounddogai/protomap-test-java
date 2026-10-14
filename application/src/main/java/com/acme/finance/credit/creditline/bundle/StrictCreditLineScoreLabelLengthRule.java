package com.acme.finance.credit.creditline.bundle;

import java.util.ArrayList;
import java.util.List;

public record StrictCreditLineScoreLabelLengthRule(int maxLength) implements StrictCreditLineScoreRule {
    @Override
    public List<String> check(StrictCreditLineScore item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
