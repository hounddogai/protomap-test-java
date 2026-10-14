package com.acme.finance.cashmgmt.cashposition.metric;

import java.util.ArrayList;
import java.util.List;

public final class CashPositionSnapshotRules {
    private CashPositionSnapshotRules() {}

    public static CashPositionSnapshotValidator defaultCashPositionSnapshotValidator() {
        return new CashPositionSnapshotValidator(
                new ArrayList<>(List.of(
                        new CashPositionSnapshotRequiredInvoiceRefRule("cash position snapshot needs an entry"),
                        new CashPositionSnapshotAllowedCodeRule(new ArrayList<>(List.of("legacy", "lenient"))),
                        new CashPositionSnapshotRegionLengthRule(255),
                        new CashPositionSnapshotRequiredRegionRule("cash position snapshot needs a value"),
                        new CashPositionSnapshotCodePrefixRule("Q"))));
    }
}
