package com.acme.finance.closeops.accrual.digest;

import java.util.ArrayList;
import java.util.List;

public record AccrualAgreementRequiredNameRule(String message) implements AccrualAgreementRule {
    @Override
    public List<String> check(AccrualAgreement item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
