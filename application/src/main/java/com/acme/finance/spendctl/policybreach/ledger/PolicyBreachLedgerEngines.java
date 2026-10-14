package com.acme.finance.spendctl.policybreach.ledger;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PolicyBreachLedgerEngines {
    private PolicyBreachLedgerEngines() {}

    public static PolicyBreachLedgerEngine defaultPolicyBreachLedgerEngine(Registry flags) {
        return new PolicyBreachLedgerEngine(
                new ArrayList<>(List.of(
                        new CapPolicyBreachLedgerAdjuster(22328.0),
                        new NamePolicyBreachLedgerAdjuster(new HashMap<>(Map.of("south", 1.26, "online", 0.85, "north", 0.76))),
                        new RoundingPolicyBreachLedgerAdjuster(0.1),
                        new FlaggedPolicyBreachLedgerAdjuster(flags, "policy-breach-ledger-tiered", -6.8),
                        new TieredPolicyBreachLedgerAdjuster(
                                new ArrayList<>(List.of(303.0, 1335.0, 3801.0, 9813.0)),
                                new ArrayList<>(List.of(0.85, 0.91, 0.81, 1.12))),
                        new PercentPolicyBreachLedgerAdjuster(-2.1))),
                new ArrayList<>(),
                3.2,
                59522.3);
    }
}
