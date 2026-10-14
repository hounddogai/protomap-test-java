package com.acme.finance.credit.rating.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record CappedRatingOverrideLabelLengthRule(int maxLength) implements CappedRatingOverrideRule {
    @Override
    public List<String> check(CappedRatingOverride item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
