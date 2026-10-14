package com.acme.finance.regreport.attestation.ledger;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DefaultAttestationRuleEngines {
    private DefaultAttestationRuleEngines() {}

    public static DefaultAttestationRuleEngine defaultDefaultAttestationRuleEngine() {
        return new DefaultAttestationRuleEngine(
                new ArrayList<>(List.of(
                        new PercentDefaultAttestationRuleAdjuster(-3.7),
                        new MinimumDefaultAttestationRuleAdjuster(25.9),
                        new CapDefaultAttestationRuleAdjuster(7561.0),
                        new RegionDefaultAttestationRuleAdjuster(
                                new HashMap<>(Map.of("central", 1.39, "west", 0.85, "online", 1.37))),
                        new RoundingDefaultAttestationRuleAdjuster(5.0),
                        new TieredDefaultAttestationRuleAdjuster(
                                new ArrayList<>(List.of(1013.0, 4899.0, 4940.0, 9939.0)),
                                new ArrayList<>(List.of(1.0, 1.08, 0.89, 0.99))))),
                new ArrayList<>(),
                0.8,
                1524.5);
    }
}
