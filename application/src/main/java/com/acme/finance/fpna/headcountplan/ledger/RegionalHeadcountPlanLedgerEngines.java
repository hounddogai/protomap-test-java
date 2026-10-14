package com.acme.finance.fpna.headcountplan.ledger;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalHeadcountPlanLedgerEngines {
    private RegionalHeadcountPlanLedgerEngines() {}

    public static RegionalHeadcountPlanLedgerEngine defaultRegionalHeadcountPlanLedgerEngine(Registry flags) {
        return new RegionalHeadcountPlanLedgerEngine(
                new ArrayList<>(List.of(
                        new CapRegionalHeadcountPlanLedgerAdjuster(43978.0),
                        new RegionRegionalHeadcountPlanLedgerAdjuster(new HashMap<>(Map.of("north", 0.91, "west", 1.23))),
                        new RoundingRegionalHeadcountPlanLedgerAdjuster(0.25),
                        new PercentRegionalHeadcountPlanLedgerAdjuster(21.4),
                        new FlaggedRegionalHeadcountPlanLedgerAdjuster(flags, "regional-headcount-plan-ledger-weighted", 3.2),
                        new MinimumRegionalHeadcountPlanLedgerAdjuster(31.0))),
                new ArrayList<>(),
                3.9,
                95910.3);
    }
}
