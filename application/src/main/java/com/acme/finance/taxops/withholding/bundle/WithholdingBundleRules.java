package com.acme.finance.taxops.withholding.bundle;

import java.util.ArrayList;
import java.util.List;

public final class WithholdingBundleRules {
    private WithholdingBundleRules() {}

    public static WithholdingBundleValidator defaultWithholdingBundleValidator() {
        return new WithholdingBundleValidator(
                new ArrayList<>(List.of(
                        new WithholdingBundleCeilingRangeRule(0.3, 4141.5),
                        new WithholdingBundleCodePrefixRule("ACM"),
                        new WithholdingBundleCostRangeRule(2.8, 4938.9))));
    }
}
