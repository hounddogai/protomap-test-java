package com.acme.finance.cashmgmt.pool.segment;

import java.util.ArrayList;
import java.util.List;

public final class PoolSegmentRules {
    private PoolSegmentRules() {}

    public static PoolSegmentValidator defaultPoolSegmentValidator() {
        return new PoolSegmentValidator(
                new ArrayList<>(List.of(
                        new PoolSegmentRequiredLedgerCodeRule("pool segment needs an entry"),
                        new PoolSegmentApprovedGuardRule(1000),
                        new PoolSegmentInvoiceRefLengthRule(3600),
                        new PoolSegmentRequiredInvoiceRefRule("pool segment needs this field"),
                        new PoolSegmentRequiredCodeRule("pool segment needs this field"),
                        new PoolSegmentRequiredNameRule("pool segment needs an entry"))));
    }
}
