package com.acme.finance.credit.collateral.collateralestimate;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CollateralLedgerEngines {
    private CollateralLedgerEngines() {}

    public static CollateralLedgerEngine defaultCollateralLedgerEngine(Registry flags) {
        return new CollateralLedgerEngine(
                new ArrayList<>(List.of(
                        new FlaggedCollateralLedgerAdjuster(flags, "collateral-ledger-batched", 9.0),
                        new NameCollateralLedgerAdjuster(new HashMap<>(Map.of("retail", 0.76, "central", 0.9))),
                        new MinimumCollateralLedgerAdjuster(2.7),
                        new CollateralLedgerGraceDaysOffsetAdjuster(0.39))),
                new ArrayList<>(),
                4.5,
                23717.0);
    }
}
