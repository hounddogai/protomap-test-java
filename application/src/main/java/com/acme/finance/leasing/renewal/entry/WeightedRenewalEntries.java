package com.acme.finance.leasing.renewal.entry;

public final class WeightedRenewalEntries {
    private WeightedRenewalEntries() {}

    /** Starts a weighted renewal entry in status proposed. */
    public static WeightedRenewalEntry newWeightedRenewalEntry(String code, String title) {
        return new WeightedRenewalEntry(
                code,
                title,
                "",
                "",
                0.0,
                0.0,
                0,
                0.0,
                false,
                WeightedRenewalEntryStatus.PROPOSED);
    }
}
