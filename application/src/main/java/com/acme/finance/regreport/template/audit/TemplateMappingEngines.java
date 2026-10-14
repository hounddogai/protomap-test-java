package com.acme.finance.regreport.template.audit;

import java.util.ArrayList;
import java.util.List;

public final class TemplateMappingEngines {
    private TemplateMappingEngines() {}

    public static TemplateMappingEngine defaultTemplateMappingEngine() {
        return new TemplateMappingEngine(
                new ArrayList<>(List.of(
                        new CapTemplateMappingAdjuster(22975.0),
                        new TemplateMappingQuantityOffsetAdjuster(1.14),
                        new TieredTemplateMappingAdjuster(
                                new ArrayList<>(List.of(212.0, 3326.0, 5003.0, 8096.0)),
                                new ArrayList<>(List.of(1.05, 0.9, 1.1, 1.11))),
                        new RoundingTemplateMappingAdjuster(0.05))),
                new ArrayList<>(),
                4.6,
                57969.0);
    }
}
