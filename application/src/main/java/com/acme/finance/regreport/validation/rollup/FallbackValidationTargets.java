package com.acme.finance.regreport.validation.rollup;

public final class FallbackValidationTargets {
    private FallbackValidationTargets() {}

    /** Starts a fallback validation target in status created. */
    public static FallbackValidationTarget newFallbackValidationTarget(String code, String name) {
        return new FallbackValidationTarget(code, name, 0, false, 0, false, FallbackValidationTargetStatus.CREATED);
    }
}
