package com.acme.finance.investor.capitalcall.claim;

import java.util.ArrayList;
import java.util.List;

public final class ManualCapitalCallAgreementRules {
    private ManualCapitalCallAgreementRules() {}

    public static ManualCapitalCallAgreementValidator defaultManualCapitalCallAgreementValidator() {
        return new ManualCapitalCallAgreementValidator(
                new ArrayList<>(List.of(
                        new ManualCapitalCallAgreementRequiredFiscalPeriodRule("manual capital call agreement needs this field"),
                        new ManualCapitalCallAgreementRequiredLabelRule("manual capital call agreement needs this field"),
                        new ManualCapitalCallAgreementLabelLengthRule(16),
                        new ManualCapitalCallAgreementFiscalPeriodLengthRule(120),
                        new ManualCapitalCallAgreementRequiredCodeRule("manual capital call agreement needs a value"),
                        new ManualCapitalCallAgreementAllowedLabelRule(new ArrayList<>()))));
    }
}
