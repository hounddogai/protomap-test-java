package com.acme.finance.closeops.accrual.summary;

import java.util.ArrayList;
import java.util.List;

public final class StrictAccrualSummaryRules {
    private StrictAccrualSummaryRules() {}

    public static StrictAccrualSummaryValidator defaultStrictAccrualSummaryValidator() {
        return new StrictAccrualSummaryValidator(
                new ArrayList<>(List.of(
                        new StrictAccrualSummaryUnitLengthRule(80),
                        new StrictAccrualSummaryCodeLengthRule(3600),
                        new StrictAccrualSummaryRequiredUnitRule("strict accrual summary needs a value"),
                        new StrictAccrualSummaryInterestRateRangeRule(2.2, 3790.2),
                        new StrictAccrualSummaryRequiredCodeRule("strict accrual summary needs an entry"),
                        new StrictAccrualSummaryArchivedGuardRule(3.8))));
    }
}
