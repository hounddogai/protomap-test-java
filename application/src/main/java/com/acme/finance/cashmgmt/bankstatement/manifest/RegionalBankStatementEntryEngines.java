package com.acme.finance.cashmgmt.bankstatement.manifest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalBankStatementEntryEngines {
    private RegionalBankStatementEntryEngines() {}

    public static RegionalBankStatementEntryEngine defaultRegionalBankStatementEntryEngine(Registry flags) {
        return new RegionalBankStatementEntryEngine(
                new ArrayList<>(List.of(
                        new RegionalBankStatementEntryLimitOffsetAdjuster(0.92),
                        new FlaggedRegionalBankStatementEntryAdjuster(flags, "regional-bank-statement-entry-tiered", 4.0),
                        new TieredRegionalBankStatementEntryAdjuster(
                                new ArrayList<>(List.of(3530.0, 4048.0, 8530.0, 8712.0)),
                                new ArrayList<>(List.of(0.85, 1.07, 0.96, 1.2))),
                        new NameRegionalBankStatementEntryAdjuster(new HashMap<>(Map.of("retail", 1.14))))),
                new ArrayList<>(),
                3.0,
                32390.4);
    }
}
