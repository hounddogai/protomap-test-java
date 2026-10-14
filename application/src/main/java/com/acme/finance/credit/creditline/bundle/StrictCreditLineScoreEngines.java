package com.acme.finance.credit.creditline.bundle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class StrictCreditLineScoreEngines {
    private StrictCreditLineScoreEngines() {}

    public static StrictCreditLineScoreEngine defaultStrictCreditLineScoreEngine(Registry flags) {
        return new StrictCreditLineScoreEngine(
                new ArrayList<>(List.of(
                        new MinimumStrictCreditLineScoreAdjuster(6.3),
                        new CapStrictCreditLineScoreAdjuster(41296.0),
                        new FlaggedStrictCreditLineScoreAdjuster(flags, "strict-credit-line-score-pending", -8.9))),
                new ArrayList<>(),
                4.0,
                82680.0);
    }
}
