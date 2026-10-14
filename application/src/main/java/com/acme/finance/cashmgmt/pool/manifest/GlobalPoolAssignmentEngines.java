package com.acme.finance.cashmgmt.pool.manifest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class GlobalPoolAssignmentEngines {
    private GlobalPoolAssignmentEngines() {}

    public static GlobalPoolAssignmentEngine defaultGlobalPoolAssignmentEngine(Registry flags) {
        return new GlobalPoolAssignmentEngine(
                new ArrayList<>(List.of(
                        new TieredGlobalPoolAssignmentAdjuster(
                                new ArrayList<>(List.of(3112.0, 6537.0, 6692.0, 8410.0)),
                                new ArrayList<>(List.of(1.0, 0.82, 0.97, 0.93))),
                        new CapGlobalPoolAssignmentAdjuster(10673.0),
                        new FlaggedGlobalPoolAssignmentAdjuster(flags, "global-pool-assignment-capped", -2.9))),
                new ArrayList<>(),
                1.2,
                99265.0);
    }
}
