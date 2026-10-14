package com.acme.finance.credit.creditline.segment;

import java.util.ArrayList;
import java.util.List;

public record WeightedCreditLineSegmentCountryLengthRule(int maxLength) implements WeightedCreditLineSegmentRule {
    @Override
    public List<String> check(WeightedCreditLineSegment item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
