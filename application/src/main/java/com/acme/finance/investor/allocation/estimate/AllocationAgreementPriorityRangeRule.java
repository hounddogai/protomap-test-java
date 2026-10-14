package com.acme.finance.investor.allocation.estimate;

import java.util.ArrayList;
import java.util.List;

public record AllocationAgreementPriorityRangeRule(int min, int max) implements AllocationAgreementRule {
    @Override
    public List<String> check(AllocationAgreement item) {
        int value = item.getPriority();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("priority %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
