package com.acme.finance.cashmgmt.cashposition.agreement;

import java.util.ArrayList;
import java.util.List;

public record ScheduledCashPositionAgreementRequiredCodeRule(
        String message) implements ScheduledCashPositionAgreementRule {
    @Override
    public List<String> check(ScheduledCashPositionAgreement item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
