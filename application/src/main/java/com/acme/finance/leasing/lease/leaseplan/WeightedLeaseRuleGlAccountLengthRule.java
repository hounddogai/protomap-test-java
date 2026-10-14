package com.acme.finance.leasing.lease.leaseplan;

import java.util.ArrayList;
import java.util.List;

public record WeightedLeaseRuleGlAccountLengthRule(int maxLength) implements WeightedLeaseRuleRule {
    @Override
    public List<String> check(WeightedLeaseRule item) {
        int size = item.getGlAccount().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("gl account is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
