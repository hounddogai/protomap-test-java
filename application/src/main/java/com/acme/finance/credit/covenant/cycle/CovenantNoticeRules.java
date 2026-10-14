package com.acme.finance.credit.covenant.cycle;

import java.util.ArrayList;
import java.util.List;

public final class CovenantNoticeRules {
    private CovenantNoticeRules() {}

    public static CovenantNoticeValidator defaultCovenantNoticeValidator() {
        return new CovenantNoticeValidator(
                new ArrayList<>(List.of(
                        new CovenantNoticeRequiredUnitRule("covenant notice needs an entry"),
                        new CovenantNoticeLabelLengthRule(16),
                        new CovenantNoticePrincipalRangeRule(2.5, 432.1),
                        new CovenantNoticeCodeLengthRule(80))));
    }
}
