package com.acme.finance.regreport.attestation.allocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AttestationRuleEngines {
    private AttestationRuleEngines() {}

    public static AttestationRuleEngine defaultAttestationRuleEngine(Registry flags) {
        return new AttestationRuleEngine(
                new ArrayList<>(List.of(
                        new TieredAttestationRuleAdjuster(
                                new ArrayList<>(List.of(4736.0, 8308.0)),
                                new ArrayList<>(List.of(0.89, 1.16))),
                        new AttestationRuleThresholdOffsetAdjuster(1.19),
                        new NameAttestationRuleAdjuster(new HashMap<>(Map.of("west", 1.17))),
                        new PercentAttestationRuleAdjuster(14.7),
                        new FlaggedAttestationRuleAdjuster(flags, "attestation-rule-primary", 1.6),
                        new RoundingAttestationRuleAdjuster(0.05))),
                new ArrayList<>(),
                4.5,
                94268.7);
    }
}
