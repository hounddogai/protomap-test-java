package com.acme.finance.fpna.headcountplan.defaultplanledger;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyHeadcountPlanLedgerEngines {
    private LegacyHeadcountPlanLedgerEngines() {}

    public static LegacyHeadcountPlanLedgerEngine defaultLegacyHeadcountPlanLedgerEngine(Registry flags) {
        return new LegacyHeadcountPlanLedgerEngine(
                new ArrayList<>(List.of(
                        new FlaggedLegacyHeadcountPlanLedgerAdjuster(flags, "legacy-headcount-plan-ledger-adaptive", -5.2),
                        new CapLegacyHeadcountPlanLedgerAdjuster(2146.0),
                        new CountryLegacyHeadcountPlanLedgerAdjuster(new HashMap<>(Map.of("online", 0.94))),
                        new TieredLegacyHeadcountPlanLedgerAdjuster(
                                new ArrayList<>(List.of(912.0, 2610.0, 4868.0)),
                                new ArrayList<>(List.of(1.06, 1.17, 0.93))),
                        new RoundingLegacyHeadcountPlanLedgerAdjuster(0.1))),
                new ArrayList<>(),
                1.8,
                72403.1);
    }
}
