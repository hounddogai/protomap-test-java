package com.acme.finance.spendctl.purchasecard.assignment;

public final class WeightedPurchaseCardRecords {
    private WeightedPurchaseCardRecords() {}

    /** Starts a weighted purchase card record in status open. */
    public static WeightedPurchaseCardRecord newWeightedPurchaseCardRecord(String code, String name) {
        return new WeightedPurchaseCardRecord(
                code,
                name,
                "",
                0,
                0,
                "",
                0,
                "",
                0,
                0.0,
                WeightedPurchaseCardRecordStatus.OPEN);
    }
}
