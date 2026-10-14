package com.acme.finance.credit.rating.target;

import java.util.ArrayList;
import java.util.List;

public record RatingRecordTitleLengthRule(int maxLength) implements RatingRecordRule {
    @Override
    public List<String> check(RatingRecord item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
