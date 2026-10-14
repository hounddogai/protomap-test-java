package com.acme.finance.credit.covenant.mapping;

import java.util.ArrayList;
import java.util.List;

public final class CovenantMappingEngines {
    private CovenantMappingEngines() {}

    public static CovenantMappingEngine defaultCovenantMappingEngine() {
        return new CovenantMappingEngine(
                new ArrayList<>(List.of(
                        new CapCovenantMappingAdjuster(9222.0),
                        new RoundingCovenantMappingAdjuster(5.0),
                        new TieredCovenantMappingAdjuster(
                                new ArrayList<>(List.of(1771.0, 4063.0, 5975.0, 6946.0)),
                                new ArrayList<>(List.of(1.19, 0.94, 1.06, 1.08))))),
                new ArrayList<>(),
                2.6,
                36922.4);
    }
}
