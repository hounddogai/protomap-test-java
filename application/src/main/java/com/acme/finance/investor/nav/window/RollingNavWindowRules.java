package com.acme.finance.investor.nav.window;

import java.util.ArrayList;
import java.util.List;

public final class RollingNavWindowRules {
    private RollingNavWindowRules() {}

    public static RollingNavWindowValidator defaultRollingNavWindowValidator() {
        return new RollingNavWindowValidator(
                new ArrayList<>(List.of(
                        new RollingNavWindowRequiredLedgerCodeRule("rolling nav window needs this field"),
                        new RollingNavWindowTagsLimitRule(3600, new ArrayList<>(List.of("default", "fallback", "seasonal"))),
                        new RollingNavWindowRequiredTitleRule("rolling nav window needs an entry"),
                        new RollingNavWindowLedgerCodeLengthRule(16),
                        new RollingNavWindowTitleLengthRule(86400),
                        new RollingNavWindowActiveGuardRule(32))));
    }
}
