package com.acme.finance.credit.covenant.mapping;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CovenantRequestEngines {
    private CovenantRequestEngines() {}

    public static CovenantRequestEngine defaultCovenantRequestEngine(Registry flags) {
        return new CovenantRequestEngine(
                new ArrayList<>(List.of(
                        new TieredCovenantRequestAdjuster(
                                new ArrayList<>(List.of(2796.0, 7264.0, 7376.0, 9263.0)),
                                new ArrayList<>(List.of(0.91, 1.03, 1.17, 0.91))),
                        new FlaggedCovenantRequestAdjuster(flags, "covenant-request-seasonal", -4.1),
                        new RoundingCovenantRequestAdjuster(0.5),
                        new CapCovenantRequestAdjuster(35293.0))),
                new ArrayList<>(),
                2.7,
                25391.6);
    }
}
