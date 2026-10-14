package com.acme.finance.fpna.allocation.agreement;

import java.util.ArrayList;
import java.util.List;

public record AllocationAgreementRequiredCodeRule(String message) implements AllocationAgreementRule {
    @Override
    public List<String> check(AllocationAgreement item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
