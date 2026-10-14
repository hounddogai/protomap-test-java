package com.acme.finance.cashmgmt.cashposition.agreement;

import java.util.ArrayList;
import java.util.List;

public record ScheduledCashPositionAgreementCodeLengthRule(
        int maxLength) implements ScheduledCashPositionAgreementRule {
    @Override
    public List<String> check(ScheduledCashPositionAgreement item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
