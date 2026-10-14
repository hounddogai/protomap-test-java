package com.acme.finance.revrec.standaloneprice.draft;

public final class BatchedStandalonePricePreferences {
    private BatchedStandalonePricePreferences() {}

    /** Starts a batched standalone price preference in status draft. */
    public static BatchedStandalonePricePreference newBatchedStandalonePricePreference(String code, String label) {
        return new BatchedStandalonePricePreference(
                code,
                label,
                0.0,
                0,
                0,
                0.0,
                BatchedStandalonePricePreferenceStatus.DRAFT);
    }
}
