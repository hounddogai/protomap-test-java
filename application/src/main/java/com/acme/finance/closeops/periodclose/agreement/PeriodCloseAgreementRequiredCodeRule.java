package com.acme.finance.closeops.periodclose.agreement;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseAgreementRequiredCodeRule(String message) implements PeriodCloseAgreementRule {
    @Override
    public List<String> check(PeriodCloseAgreement item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
