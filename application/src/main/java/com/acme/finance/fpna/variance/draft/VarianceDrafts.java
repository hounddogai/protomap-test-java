package com.acme.finance.fpna.variance.draft;

public final class VarianceDrafts {
    private VarianceDrafts() {}

    /** Starts a variance draft in status idle. */
    public static VarianceDraft newVarianceDraft(String code, String name) {
        return new VarianceDraft(code, name, 0.0, 0.0, "", 0.0, 0, VarianceDraftStatus.IDLE);
    }
}
