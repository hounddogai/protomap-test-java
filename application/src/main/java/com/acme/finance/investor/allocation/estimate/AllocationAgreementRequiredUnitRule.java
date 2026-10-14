package com.acme.finance.investor.allocation.estimate;

import java.util.ArrayList;
import java.util.List;

public record AllocationAgreementRequiredUnitRule(String message) implements AllocationAgreementRule {
    @Override
    public List<String> check(AllocationAgreement item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
