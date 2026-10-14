package com.acme.finance.fpna.headcountplan.bundle;

import java.util.ArrayList;
import java.util.List;

public final class LenientHeadcountPlanBundleRules {
    private LenientHeadcountPlanBundleRules() {}

    public static LenientHeadcountPlanBundleValidator defaultLenientHeadcountPlanBundleValidator() {
        return new LenientHeadcountPlanBundleValidator(
                new ArrayList<>(List.of(
                        new LenientHeadcountPlanBundleRequiredCodeRule("lenient headcount plan bundle needs an entry"),
                        new LenientHeadcountPlanBundleCodePrefixRule("REF"),
                        new LenientHeadcountPlanBundleOwnerIdLengthRule(86400))));
    }
}
