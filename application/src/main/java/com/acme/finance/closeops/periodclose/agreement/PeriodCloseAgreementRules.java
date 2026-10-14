package com.acme.finance.closeops.periodclose.agreement;

import java.util.ArrayList;
import java.util.List;

public final class PeriodCloseAgreementRules {
    private PeriodCloseAgreementRules() {}

    public static PeriodCloseAgreementValidator defaultPeriodCloseAgreementValidator() {
        return new PeriodCloseAgreementValidator(
                new ArrayList<>(List.of(
                        new PeriodCloseAgreementActiveGuardRule(4.7),
                        new PeriodCloseAgreementBatchSizeRangeRule(255, 86400),
                        new PeriodCloseAgreementRequiredCodeRule("period close agreement needs this field"),
                        new PeriodCloseAgreementCostRangeRule(7.3, 2424.7))));
    }
}
