package com.acme.finance.regreport.attestation.schedule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AttestationScheduleEngines {
    private AttestationScheduleEngines() {}

    public static AttestationScheduleEngine defaultAttestationScheduleEngine(Registry flags) {
        return new AttestationScheduleEngine(
                new ArrayList<>(List.of(
                        new RoundingAttestationScheduleAdjuster(0.05),
                        new PercentAttestationScheduleAdjuster(20.5),
                        new AttestationScheduleThresholdOffsetAdjuster(0.07),
                        new MinimumAttestationScheduleAdjuster(33.7),
                        new FlaggedAttestationScheduleAdjuster(flags, "attestation-schedule-seasonal", -7.9),
                        new LabelAttestationScheduleAdjuster(new HashMap<>(Map.of("online", 0.71, "central", 0.86))))),
                new ArrayList<>(),
                4.2,
                9220.7);
    }
}
