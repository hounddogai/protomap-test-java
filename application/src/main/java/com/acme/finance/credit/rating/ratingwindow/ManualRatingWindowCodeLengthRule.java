package com.acme.finance.credit.rating.ratingwindow;

import java.util.ArrayList;
import java.util.List;

public record ManualRatingWindowCodeLengthRule(int maxLength) implements ManualRatingWindowRule {
    @Override
    public List<String> check(ManualRatingWindow item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
