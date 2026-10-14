package com.acme.finance.cashmgmt.cashposition.agreement;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledCashPositionAgreementRules {
    private ScheduledCashPositionAgreementRules() {}

    public static ScheduledCashPositionAgreementValidator defaultScheduledCashPositionAgreementValidator() {
        return new ScheduledCashPositionAgreementValidator(
                new ArrayList<>(List.of(
                        new ScheduledCashPositionAgreementRequiredCodeRule("scheduled cash position agreement needs this field"),
                        new ScheduledCashPositionAgreementAllowedLabelRule(new ArrayList<>()),
                        new ScheduledCashPositionAgreementRequiredLabelRule("scheduled cash position agreement needs an entry"),
                        new ScheduledCashPositionAgreementCodeLengthRule(86400),
                        new ScheduledCashPositionAgreementCodePrefixRule("REF"))));
    }
}
