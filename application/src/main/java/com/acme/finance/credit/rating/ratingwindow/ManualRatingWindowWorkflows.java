package com.acme.finance.credit.rating.ratingwindow;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ManualRatingWindowWorkflows {
    private ManualRatingWindowWorkflows() {}

    public static ManualRatingWindowWorkflow newManualRatingWindowWorkflow(ManualRatingWindowStore store, Clock clock) {
        return new ManualRatingWindowWorkflow(
                store,
                ManualRatingWindowRules.defaultManualRatingWindowValidator(),
                clock,
                new ArrayList<>(),
                ManualRatingWindowEngines.defaultManualRatingWindowEngine());
    }
}
