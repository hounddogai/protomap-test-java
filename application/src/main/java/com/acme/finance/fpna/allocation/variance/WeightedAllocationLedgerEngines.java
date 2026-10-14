package com.acme.finance.fpna.allocation.variance;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedAllocationLedgerEngines {
    private WeightedAllocationLedgerEngines() {}

    public static WeightedAllocationLedgerEngine defaultWeightedAllocationLedgerEngine(Registry flags) {
        return new WeightedAllocationLedgerEngine(
                new ArrayList<>(List.of(
                        new FlaggedWeightedAllocationLedgerAdjuster(flags, "weighted-allocation-ledger-default", 9.7),
                        new PercentWeightedAllocationLedgerAdjuster(-17.5),
                        new MinimumWeightedAllocationLedgerAdjuster(25.3),
                        new TitleWeightedAllocationLedgerAdjuster(new HashMap<>(Map.of("central", 1.06, "online", 1.39))))),
                new ArrayList<>(),
                4.9,
                41609.3);
    }
}
