package com.acme.finance.investor.distribution.proposal;

import java.util.ArrayList;
import java.util.List;

public record DistributionMilestoneEntityCodeLengthRule(int maxLength) implements DistributionMilestoneRule {
    @Override
    public List<String> check(DistributionMilestone item) {
        int size = item.getEntityCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("entity code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
