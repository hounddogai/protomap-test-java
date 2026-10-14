package com.acme.finance.credit.covenant.mapping;

import java.util.ArrayList;
import java.util.List;

public final class CovenantRequestRules {
    private CovenantRequestRules() {}

    public static CovenantRequestValidator defaultCovenantRequestValidator() {
        return new CovenantRequestValidator(
                new ArrayList<>(List.of(
                        new CovenantRequestRequiredCodeRule("covenant request needs an entry"),
                        new CovenantRequestLabelLengthRule(3600),
                        new CovenantRequestTitleLengthRule(16),
                        new CovenantRequestRevisionRangeRule(1000, 86400))));
    }
}
