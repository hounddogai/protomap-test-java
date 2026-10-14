package com.acme.finance.credit.rating.target;

import java.util.ArrayList;
import java.util.List;

public record RatingRecordPhoneLengthRule(int maxLength) implements RatingRecordRule {
    @Override
    public List<String> check(RatingRecord item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
