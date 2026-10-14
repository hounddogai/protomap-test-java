package com.acme.finance.leasing.lease.leaserollup;

import java.util.ArrayList;
import java.util.List;

public record BatchedLeaseMilestoneCountryLengthRule(int maxLength) implements BatchedLeaseMilestoneRule {
    @Override
    public List<String> check(BatchedLeaseMilestone item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
