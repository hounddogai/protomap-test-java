package com.acme.finance.cashmgmt.sweep.proposal;

import java.util.ArrayList;
import java.util.List;

public final class FallbackSweepLedgerRules {
    private FallbackSweepLedgerRules() {}

    public static FallbackSweepLedgerValidator defaultFallbackSweepLedgerValidator() {
        return new FallbackSweepLedgerValidator(
                new ArrayList<>(List.of(
                        new FallbackSweepLedgerRequiredLabelRule("fallback sweep ledger needs this field"),
                        new FallbackSweepLedgerTagsLimitRule(3600, new ArrayList<>(List.of("legacy"))),
                        new FallbackSweepLedgerVersionRangeRule(80, 86400),
                        new FallbackSweepLedgerCodePrefixRule("REF"))));
    }
}
