package com.acme.finance.credit.creditline.lineplan;

import java.util.ArrayList;
import java.util.List;

public record CappedCreditLineOverrideLabelLengthRule(int maxLength) implements CappedCreditLineOverrideRule {
    @Override
    public List<String> check(CappedCreditLineOverride item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
