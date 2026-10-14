package com.acme.finance.credit.rating.target;

import java.util.ArrayList;
import java.util.List;

public record RatingDraftLabelLengthRule(int maxLength) implements RatingDraftRule {
    @Override
    public List<String> check(RatingDraft item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
