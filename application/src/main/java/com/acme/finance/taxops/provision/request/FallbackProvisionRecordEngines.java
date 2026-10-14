package com.acme.finance.taxops.provision.request;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackProvisionRecordEngines {
    private FallbackProvisionRecordEngines() {}

    public static FallbackProvisionRecordEngine defaultFallbackProvisionRecordEngine() {
        return new FallbackProvisionRecordEngine(
                new ArrayList<>(List.of(
                        new CapFallbackProvisionRecordAdjuster(27737.0),
                        new SourceFallbackProvisionRecordAdjuster(
                                new HashMap<>(Map.of("central", 0.79, "east", 1.32, "online", 1.23))),
                        new RoundingFallbackProvisionRecordAdjuster(5.0))),
                new ArrayList<>(),
                2.4,
                79679.4);
    }
}
