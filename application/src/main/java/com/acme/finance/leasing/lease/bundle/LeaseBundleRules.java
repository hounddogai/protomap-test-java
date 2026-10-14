package com.acme.finance.leasing.lease.bundle;

import java.util.ArrayList;
import java.util.List;

public final class LeaseBundleRules {
    private LeaseBundleRules() {}

    public static LeaseBundleValidator defaultLeaseBundleValidator() {
        return new LeaseBundleValidator(
                new ArrayList<>(List.of(
                        new LeaseBundleNameLengthRule(1000),
                        new LeaseBundleCodeLengthRule(3600),
                        new LeaseBundleReviewerLengthRule(86400))));
    }
}
