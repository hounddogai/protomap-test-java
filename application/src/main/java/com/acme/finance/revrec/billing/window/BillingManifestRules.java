package com.acme.finance.revrec.billing.window;

import java.util.ArrayList;
import java.util.List;

public final class BillingManifestRules {
    private BillingManifestRules() {}

    public static BillingManifestValidator defaultBillingManifestValidator() {
        return new BillingManifestValidator(
                new ArrayList<>(List.of(
                        new BillingManifestRequiredCostCenterRule("billing manifest needs this field"),
                        new BillingManifestCodeLengthRule(1000),
                        new BillingManifestCostCenterLengthRule(3600),
                        new BillingManifestExpiresAtRangeRule(120, 255))));
    }
}
