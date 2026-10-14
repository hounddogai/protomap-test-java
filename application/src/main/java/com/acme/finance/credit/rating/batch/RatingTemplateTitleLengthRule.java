package com.acme.finance.credit.rating.batch;

import java.util.ArrayList;
import java.util.List;

public record RatingTemplateTitleLengthRule(int maxLength) implements RatingTemplateRule {
    @Override
    public List<String> check(RatingTemplate item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
