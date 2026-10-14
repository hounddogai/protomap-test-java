package com.acme.finance.spendctl.receipt.agreement;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledReceiptAgreementRules {
    private ScheduledReceiptAgreementRules() {}

    public static ScheduledReceiptAgreementValidator defaultScheduledReceiptAgreementValidator() {
        return new ScheduledReceiptAgreementValidator(
                new ArrayList<>(List.of(
                        new ScheduledReceiptAgreementTaxRateRangeRule(1.0, 2319.5),
                        new ScheduledReceiptAgreementPrincipalRangeRule(3.0, 4883.4),
                        new ScheduledReceiptAgreementRequiredCodeRule("scheduled receipt agreement needs this field"),
                        new ScheduledReceiptAgreementCreatedAtRangeRule(16, 1000))));
    }
}
