package com.acme.finance.cashmgmt.cashposition.agreement;

import java.util.ArrayList;
import java.util.List;

public record ScheduledCashPositionAgreementRequiredLabelRule(
        String message) implements ScheduledCashPositionAgreementRule {
    @Override
    public List<String> check(ScheduledCashPositionAgreement item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
