package com.acme.finance.leasing.rightofuse.proposal;

import java.util.ArrayList;
import java.util.List;

public final class RightOfUseMappingEngines {
    private RightOfUseMappingEngines() {}

    public static RightOfUseMappingEngine defaultRightOfUseMappingEngine() {
        return new RightOfUseMappingEngine(
                new ArrayList<>(List.of(
                        new RightOfUseMappingFloorValueOffsetAdjuster(1.86),
                        new PercentRightOfUseMappingAdjuster(-13.6),
                        new MinimumRightOfUseMappingAdjuster(33.2))),
                new ArrayList<>(),
                3.4,
                5719.8);
    }
}
