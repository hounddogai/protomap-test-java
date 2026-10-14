package com.acme.finance.leasing.lease.leaseplan;

import java.util.ArrayList;
import java.util.List;

public record WeightedLeaseRuleLabelLengthRule(int maxLength) implements WeightedLeaseRuleRule {
    @Override
    public List<String> check(WeightedLeaseRule item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
