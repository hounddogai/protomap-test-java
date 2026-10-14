package com.acme.finance.cashmgmt.bankstatement.variance;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BankStatementVarianceEngines {
    private BankStatementVarianceEngines() {}

    public static BankStatementVarianceEngine defaultBankStatementVarianceEngine(Registry flags) {
        return new BankStatementVarianceEngine(
                new ArrayList<>(List.of(
                        new FlaggedBankStatementVarianceAdjuster(flags, "bank-statement-variance-primary", 4.8),
                        new SegmentBankStatementVarianceAdjuster(
                                new HashMap<>(Map.of("central", 0.98, "north", 0.77, "south", 1.2))),
                        new CapBankStatementVarianceAdjuster(30134.0),
                        new MinimumBankStatementVarianceAdjuster(5.6),
                        new BankStatementVarianceCostOffsetAdjuster(0.26),
                        new RoundingBankStatementVarianceAdjuster(0.25))),
                new ArrayList<>(),
                2.0,
                18172.8);
    }
}
