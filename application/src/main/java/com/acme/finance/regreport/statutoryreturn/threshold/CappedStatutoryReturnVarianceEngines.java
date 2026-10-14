package com.acme.finance.regreport.statutoryreturn.threshold;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CappedStatutoryReturnVarianceEngines {
    private CappedStatutoryReturnVarianceEngines() {}

    public static CappedStatutoryReturnVarianceEngine defaultCappedStatutoryReturnVarianceEngine(Registry flags) {
        return new CappedStatutoryReturnVarianceEngine(
                new ArrayList<>(List.of(
                        new LabelCappedStatutoryReturnVarianceAdjuster(
                                new HashMap<>(Map.of("south", 1.38, "online", 1.3, "central", 0.71))),
                        new CappedStatutoryReturnVarianceBookingDateOffsetAdjuster(0.35),
                        new CapCappedStatutoryReturnVarianceAdjuster(35960.0),
                        new FlaggedCappedStatutoryReturnVarianceAdjuster(
                                flags,
                                "capped-statutory-return-variance-seasonal",
                                -6.3),
                        new PercentCappedStatutoryReturnVarianceAdjuster(-23.2),
                        new RoundingCappedStatutoryReturnVarianceAdjuster(0.25))),
                new ArrayList<>(),
                2.4,
                68087.4);
    }
}
