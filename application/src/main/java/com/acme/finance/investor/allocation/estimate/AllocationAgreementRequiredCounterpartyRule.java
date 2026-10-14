package com.acme.finance.investor.allocation.estimate;

import java.util.ArrayList;
import java.util.List;

public record AllocationAgreementRequiredCounterpartyRule(String message) implements AllocationAgreementRule {
    @Override
    public List<String> check(AllocationAgreement item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
