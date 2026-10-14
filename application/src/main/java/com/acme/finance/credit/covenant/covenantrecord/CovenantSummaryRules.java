package com.acme.finance.credit.covenant.covenantrecord;

import java.util.ArrayList;
import java.util.List;

public final class CovenantSummaryRules {
    private CovenantSummaryRules() {}

    public static CovenantSummaryValidator defaultCovenantSummaryValidator() {
        return new CovenantSummaryValidator(
                new ArrayList<>(List.of(
                        new CovenantSummaryRequiredTitleRule("covenant summary needs a value"),
                        new CovenantSummarySourceLengthRule(120),
                        new CovenantSummaryRequiredChannelRule("covenant summary needs this field"))));
    }
}
