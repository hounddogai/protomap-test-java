package com.acme.finance.spendctl.purchasecard.quota;

import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardSnapshotRules {
    private PurchaseCardSnapshotRules() {}

    public static PurchaseCardSnapshotValidator defaultPurchaseCardSnapshotValidator() {
        return new PurchaseCardSnapshotValidator(
                new ArrayList<>(List.of(
                        new PurchaseCardSnapshotRequiredCounterpartyRule("purchase card snapshot needs this field"),
                        new PurchaseCardSnapshotCodePrefixRule("REF"),
                        new PurchaseCardSnapshotRequiredFiscalPeriodRule("purchase card snapshot needs an entry"),
                        new PurchaseCardSnapshotTaxRateRangeRule(6.2, 2202.4),
                        new PurchaseCardSnapshotFiscalPeriodLengthRule(80))));
    }
}
