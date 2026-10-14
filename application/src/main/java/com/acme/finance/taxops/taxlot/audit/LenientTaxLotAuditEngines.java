package com.acme.finance.taxops.taxlot.audit;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientTaxLotAuditEngines {
    private LenientTaxLotAuditEngines() {}

    public static LenientTaxLotAuditEngine defaultLenientTaxLotAuditEngine() {
        return new LenientTaxLotAuditEngine(
                new ArrayList<>(List.of(
                        new SegmentLenientTaxLotAuditAdjuster(new HashMap<>(Map.of("east", 1.25, "west", 1.21, "online", 0.8))),
                        new TieredLenientTaxLotAuditAdjuster(
                                new ArrayList<>(List.of(100.0, 4943.0, 9732.0)),
                                new ArrayList<>(List.of(1.19, 0.96, 0.82))),
                        new CapLenientTaxLotAuditAdjuster(10471.0))),
                new ArrayList<>(),
                3.4,
                84423.1);
    }
}
