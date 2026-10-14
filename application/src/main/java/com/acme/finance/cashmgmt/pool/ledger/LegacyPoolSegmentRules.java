package com.acme.finance.cashmgmt.pool.ledger;

import java.util.ArrayList;
import java.util.List;

public final class LegacyPoolSegmentRules {
    private LegacyPoolSegmentRules() {}

    public static LegacyPoolSegmentValidator defaultLegacyPoolSegmentValidator() {
        return new LegacyPoolSegmentValidator(
                new ArrayList<>(List.of(
                        new LegacyPoolSegmentRegionLengthRule(80),
                        new LegacyPoolSegmentRequiredNameRule("legacy pool segment needs a value"),
                        new LegacyPoolSegmentCodeLengthRule(3600))));
    }
}
