package com.acme.finance.leasing.renewal.renewalpolicy;

import java.util.ArrayList;
import java.util.List;

public final class RenewalBundleRules {
    private RenewalBundleRules() {}

    public static RenewalBundleValidator defaultRenewalBundleValidator() {
        return new RenewalBundleValidator(
                new ArrayList<>(List.of(
                        new RenewalBundleCodePrefixRule("X"),
                        new RenewalBundleRequiredNameRule("renewal bundle needs an entry"),
                        new RenewalBundleRequiredCategoryRule("renewal bundle needs a value"),
                        new RenewalBundleAllowedCodeRule(new ArrayList<>(List.of("regional", "pending", "strict"))),
                        new RenewalBundleRequiredLedgerCodeRule("renewal bundle needs a value"))));
    }
}
