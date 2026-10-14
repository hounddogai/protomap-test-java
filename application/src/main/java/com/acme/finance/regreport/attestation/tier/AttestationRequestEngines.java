package com.acme.finance.regreport.attestation.tier;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AttestationRequestEngines {
    private AttestationRequestEngines() {}

    public static AttestationRequestEngine defaultAttestationRequestEngine(Registry flags) {
        return new AttestationRequestEngine(
                new ArrayList<>(List.of(
                        new MinimumAttestationRequestAdjuster(3.2),
                        new AttestationRequestBudgetOffsetAdjuster(0.94),
                        new CategoryAttestationRequestAdjuster(new HashMap<>(Map.of("east", 0.77, "south", 0.83, "west", 0.73))),
                        new PercentAttestationRequestAdjuster(-16.8),
                        new CapAttestationRequestAdjuster(5461.0),
                        new FlaggedAttestationRequestAdjuster(flags, "attestation-request-lenient", -7.8))),
                new ArrayList<>(),
                3.1,
                20545.1);
    }
}
