package com.acme.finance.credit.covenant.audit;

import java.util.ArrayList;
import java.util.List;

public final class CovenantDraftRules {
    private CovenantDraftRules() {}

    public static CovenantDraftValidator defaultCovenantDraftValidator() {
        return new CovenantDraftValidator(
                new ArrayList<>(List.of(
                        new CovenantDraftRequiredTitleRule("covenant draft needs an entry"),
                        new CovenantDraftRequiredCodeRule("covenant draft needs an entry"),
                        new CovenantDraftRequiredLocaleRule("covenant draft needs an entry"),
                        new CovenantDraftCodeLengthRule(64))));
    }
}
