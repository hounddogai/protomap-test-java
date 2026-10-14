package com.acme.finance.closeops.periodclose.mapping;

import java.util.ArrayList;
import java.util.List;

public final class PeriodCloseGroupRules {
    private PeriodCloseGroupRules() {}

    public static PeriodCloseGroupValidator defaultPeriodCloseGroupValidator() {
        return new PeriodCloseGroupValidator(
                new ArrayList<>(List.of(
                        new PeriodCloseGroupDescriptionLengthRule(86400),
                        new PeriodCloseGroupCodeLengthRule(1000),
                        new PeriodCloseGroupLedgerCodeLengthRule(32),
                        new PeriodCloseGroupCostRangeRule(3.1, 2072.2),
                        new PeriodCloseGroupRequiredNameRule("period close group needs a value"),
                        new PeriodCloseGroupRequiredDescriptionRule("period close group needs a value"))));
    }
}
