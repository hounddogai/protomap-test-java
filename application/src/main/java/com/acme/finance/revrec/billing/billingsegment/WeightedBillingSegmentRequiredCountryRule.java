package com.acme.finance.revrec.billing.billingsegment;

import java.util.ArrayList;
import java.util.List;

public record WeightedBillingSegmentRequiredCountryRule(String message) implements WeightedBillingSegmentRule {
    @Override
    public List<String> check(WeightedBillingSegment item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
