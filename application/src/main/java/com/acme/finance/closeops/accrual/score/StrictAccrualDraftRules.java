package com.acme.finance.closeops.accrual.score;

import java.util.ArrayList;
import java.util.List;

public final class StrictAccrualDraftRules {
    private StrictAccrualDraftRules() {}

    public static StrictAccrualDraftValidator defaultStrictAccrualDraftValidator() {
        return new StrictAccrualDraftValidator(
                new ArrayList<>(List.of(
                        new StrictAccrualDraftNameLengthRule(16),
                        new StrictAccrualDraftRequiredNameRule("strict accrual draft needs this field"),
                        new StrictAccrualDraftNotesLengthRule(120),
                        new StrictAccrualDraftCodePrefixRule("ACM"),
                        new StrictAccrualDraftRequiredLabelRule("strict accrual draft needs an entry"),
                        new StrictAccrualDraftAllowedNameRule(new ArrayList<>(List.of("adaptive"))))));
    }
}
