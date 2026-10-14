package com.acme.finance.fpna.variance.variancedraft;

import java.util.HashMap;

public final class FallbackVarianceDrafts {
    private FallbackVarianceDrafts() {}

    /** Starts a fallback variance draft in status planned. */
    public static FallbackVarianceDraft newFallbackVarianceDraft(String code, String title) {
        return new FallbackVarianceDraft(code, title, "", new HashMap<>(), 0, "", FallbackVarianceDraftStatus.PLANNED);
    }
}
