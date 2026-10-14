package com.acme.finance.credit.rating.target;

import java.util.ArrayList;
import java.util.List;

public record RatingRecordCodeLengthRule(int maxLength) implements RatingRecordRule {
    @Override
    public List<String> check(RatingRecord item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
