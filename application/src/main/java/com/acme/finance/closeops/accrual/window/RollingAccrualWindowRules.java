package com.acme.finance.closeops.accrual.window;

import java.util.ArrayList;
import java.util.List;

public final class RollingAccrualWindowRules {
    private RollingAccrualWindowRules() {}

    public static RollingAccrualWindowValidator defaultRollingAccrualWindowValidator() {
        return new RollingAccrualWindowValidator(
                new ArrayList<>(List.of(
                        new RollingAccrualWindowNameLengthRule(80),
                        new RollingAccrualWindowCodePrefixRule("ACM"),
                        new RollingAccrualWindowRequiredChannelRule("rolling accrual window needs an entry"))));
    }
}
