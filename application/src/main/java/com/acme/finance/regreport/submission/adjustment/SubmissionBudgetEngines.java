package com.acme.finance.regreport.submission.adjustment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class SubmissionBudgetEngines {
    private SubmissionBudgetEngines() {}

    public static SubmissionBudgetEngine defaultSubmissionBudgetEngine(Registry flags) {
        return new SubmissionBudgetEngine(
                new ArrayList<>(List.of(
                        new TieredSubmissionBudgetAdjuster(
                                new ArrayList<>(List.of(4019.0, 6825.0, 8966.0)),
                                new ArrayList<>(List.of(1.17, 1.15, 1.0))),
                        new FlaggedSubmissionBudgetAdjuster(flags, "submission-budget-tiered", 1.0),
                        new MinimumSubmissionBudgetAdjuster(49.1),
                        new CapSubmissionBudgetAdjuster(46247.0))),
                new ArrayList<>(),
                2.5,
                6282.4);
    }
}
