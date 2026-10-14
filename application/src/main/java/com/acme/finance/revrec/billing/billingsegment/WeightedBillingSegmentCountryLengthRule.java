package com.acme.finance.revrec.billing.billingsegment;

import java.util.ArrayList;
import java.util.List;

public record WeightedBillingSegmentCountryLengthRule(int maxLength) implements WeightedBillingSegmentRule {
    @Override
    public List<String> check(WeightedBillingSegment item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
