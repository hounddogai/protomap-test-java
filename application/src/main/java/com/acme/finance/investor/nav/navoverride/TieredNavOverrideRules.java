package com.acme.finance.investor.nav.navoverride;

import java.util.ArrayList;
import java.util.List;

public final class TieredNavOverrideRules {
    private TieredNavOverrideRules() {}

    public static TieredNavOverrideValidator defaultTieredNavOverrideValidator() {
        return new TieredNavOverrideValidator(
                new ArrayList<>(List.of(
                        new TieredNavOverrideRequiredCodeRule("tiered nav override needs a value"),
                        new TieredNavOverrideArchivedGuardRule(86400),
                        new TieredNavOverrideCodePrefixRule("ACM"),
                        new TieredNavOverrideCountryLengthRule(32),
                        new TieredNavOverrideRequiredExternalRefRule("tiered nav override needs this field"))));
    }
}
