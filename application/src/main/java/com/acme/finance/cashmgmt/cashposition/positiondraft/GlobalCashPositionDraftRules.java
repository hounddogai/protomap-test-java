package com.acme.finance.cashmgmt.cashposition.positiondraft;

import java.util.ArrayList;
import java.util.List;

public final class GlobalCashPositionDraftRules {
    private GlobalCashPositionDraftRules() {}

    public static GlobalCashPositionDraftValidator defaultGlobalCashPositionDraftValidator() {
        return new GlobalCashPositionDraftValidator(
                new ArrayList<>(List.of(
                        new GlobalCashPositionDraftGlAccountLengthRule(16),
                        new GlobalCashPositionDraftRequiredDescriptionRule("global cash position draft needs an entry"),
                        new GlobalCashPositionDraftRequiredLabelRule("global cash position draft needs a value"),
                        new GlobalCashPositionDraftStartsAtRangeRule(64, 64),
                        new GlobalCashPositionDraftDescriptionLengthRule(16))));
    }
}
