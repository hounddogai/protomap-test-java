package com.acme.finance.investor.nav.budget;

import java.util.ArrayList;
import java.util.List;

public final class NavAdjustmentRules {
    private NavAdjustmentRules() {}

    public static NavAdjustmentValidator defaultNavAdjustmentValidator() {
        return new NavAdjustmentValidator(
                new ArrayList<>(List.of(
                        new NavAdjustmentTitleLengthRule(64),
                        new NavAdjustmentNotesLengthRule(120),
                        new NavAdjustmentRequiredNotesRule("nav adjustment needs a value"),
                        new NavAdjustmentCodeLengthRule(255),
                        new NavAdjustmentPinnedGuardRule(5.2))));
    }
}
