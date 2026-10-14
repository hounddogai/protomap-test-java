package com.acme.finance.regreport.validation.claim;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledValidationClaimEngines {
    private ScheduledValidationClaimEngines() {}

    public static ScheduledValidationClaimEngine defaultScheduledValidationClaimEngine() {
        return new ScheduledValidationClaimEngine(
                new ArrayList<>(List.of(
                        new TieredScheduledValidationClaimAdjuster(
                                new ArrayList<>(List.of(4748.0, 4921.0, 8633.0)),
                                new ArrayList<>(List.of(1.03, 1.06, 0.82))),
                        new ChannelScheduledValidationClaimAdjuster(new HashMap<>(Map.of("east", 1.07))),
                        new CapScheduledValidationClaimAdjuster(40014.0),
                        new RoundingScheduledValidationClaimAdjuster(0.1),
                        new MinimumScheduledValidationClaimAdjuster(4.6))),
                new ArrayList<>(),
                3.8,
                75739.2);
    }
}
