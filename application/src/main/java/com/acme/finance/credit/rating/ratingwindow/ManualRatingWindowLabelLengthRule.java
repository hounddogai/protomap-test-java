package com.acme.finance.credit.rating.ratingwindow;

import java.util.ArrayList;
import java.util.List;

public record ManualRatingWindowLabelLengthRule(int maxLength) implements ManualRatingWindowRule {
    @Override
    public List<String> check(ManualRatingWindow item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
