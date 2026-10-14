package com.acme.finance.regreport.validation.claim;

public final class FallbackValidationSnapshots {
    private FallbackValidationSnapshots() {}

    /** Starts a fallback validation snapshot in status open. */
    public static FallbackValidationSnapshot newFallbackValidationSnapshot(String code, String title) {
        return new FallbackValidationSnapshot(code, title, 0, 0, 0.0, "", 0, "", FallbackValidationSnapshotStatus.OPEN);
    }
}
