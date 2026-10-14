package com.acme.finance.fpna.headcountplan.planbundle;

import java.util.ArrayList;

public final class FallbackHeadcountPlanBundles {
    private FallbackHeadcountPlanBundles() {}

    /** Starts a fallback headcount plan bundle in status requested. */
    public static FallbackHeadcountPlanBundle newFallbackHeadcountPlanBundle(String code, String name) {
        return new FallbackHeadcountPlanBundle(
                code,
                name,
                0,
                "",
                new ArrayList<>(),
                "",
                FallbackHeadcountPlanBundleStatus.REQUESTED);
    }
}
