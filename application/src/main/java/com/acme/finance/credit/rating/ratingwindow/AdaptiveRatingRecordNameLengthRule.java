package com.acme.finance.credit.rating.ratingwindow;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveRatingRecordNameLengthRule(int maxLength) implements AdaptiveRatingRecordRule {
    @Override
    public List<String> check(AdaptiveRatingRecord item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
