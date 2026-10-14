package com.acme.finance.closeops.accrual.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class ManualAccrualWindowRules {
    private ManualAccrualWindowRules() {}

    public static ManualAccrualWindowValidator defaultManualAccrualWindowValidator() {
        return new ManualAccrualWindowValidator(
                new ArrayList<>(List.of(
                        new ManualAccrualWindowAllowedLabelRule(new ArrayList<>(List.of("lenient"))),
                        new ManualAccrualWindowLabelLengthRule(64),
                        new ManualAccrualWindowEndsAtRangeRule(80, 1000),
                        new ManualAccrualWindowRequiredLabelRule("manual accrual window needs a value"),
                        new ManualAccrualWindowPinnedGuardRule(5.2),
                        new ManualAccrualWindowCodeLengthRule(255))));
    }
}
