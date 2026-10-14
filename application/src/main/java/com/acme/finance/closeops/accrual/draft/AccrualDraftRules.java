package com.acme.finance.closeops.accrual.draft;

import java.util.ArrayList;
import java.util.List;

public final class AccrualDraftRules {
    private AccrualDraftRules() {}

    public static AccrualDraftValidator defaultAccrualDraftValidator() {
        return new AccrualDraftValidator(
                new ArrayList<>(List.of(
                        new AccrualDraftRetriesRangeRule(120, 3600),
                        new AccrualDraftCodeLengthRule(255),
                        new AccrualDraftRequiredCodeRule("accrual draft needs an entry"))));
    }
}
