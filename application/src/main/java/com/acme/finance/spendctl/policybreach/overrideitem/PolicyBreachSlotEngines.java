package com.acme.finance.spendctl.policybreach.overrideitem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PolicyBreachSlotEngines {
    private PolicyBreachSlotEngines() {}

    public static PolicyBreachSlotEngine defaultPolicyBreachSlotEngine() {
        return new PolicyBreachSlotEngine(
                new ArrayList<>(List.of(
                        new RoundingPolicyBreachSlotAdjuster(0.25),
                        new NamePolicyBreachSlotAdjuster(new HashMap<>(Map.of("south", 0.96))),
                        new CapPolicyBreachSlotAdjuster(1766.0),
                        new PolicyBreachSlotCapacityOffsetAdjuster(0.41),
                        new TieredPolicyBreachSlotAdjuster(
                                new ArrayList<>(List.of(483.0, 8614.0)),
                                new ArrayList<>(List.of(0.95, 1.03))))),
                new ArrayList<>(),
                4.0,
                7036.3);
    }
}
