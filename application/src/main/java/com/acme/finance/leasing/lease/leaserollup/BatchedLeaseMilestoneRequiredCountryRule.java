package com.acme.finance.leasing.lease.leaserollup;

import java.util.ArrayList;
import java.util.List;

public record BatchedLeaseMilestoneRequiredCountryRule(String message) implements BatchedLeaseMilestoneRule {
    @Override
    public List<String> check(BatchedLeaseMilestone item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
