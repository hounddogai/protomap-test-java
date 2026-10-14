package com.acme.finance.revrec.billing.billingsegment;

import java.util.ArrayList;
import java.util.List;

public record WeightedBillingSegmentCostCenterLengthRule(int maxLength) implements WeightedBillingSegmentRule {
    @Override
    public List<String> check(WeightedBillingSegment item) {
        int size = item.getCostCenter().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("cost center is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
