package com.acme.finance.taxops.withholding.withholdingbundle;

import java.util.ArrayList;
import java.util.List;

public final class CappedWithholdingBundleRules {
    private CappedWithholdingBundleRules() {}

    public static CappedWithholdingBundleValidator defaultCappedWithholdingBundleValidator() {
        return new CappedWithholdingBundleValidator(
                new ArrayList<>(List.of(
                        new CappedWithholdingBundleDurationMinutesRangeRule(64, 1000),
                        new CappedWithholdingBundlePinnedGuardRule(80),
                        new CappedWithholdingBundleRequiredSourceRule("capped withholding bundle needs a value"),
                        new CappedWithholdingBundleRequiredTimezoneRule("capped withholding bundle needs an entry"),
                        new CappedWithholdingBundleCodePrefixRule("X"))));
    }
}
