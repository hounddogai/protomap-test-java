package com.acme.finance.taxops.withholding.withholdingreview;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class TieredWithholdingReviewWorkflows {
    private TieredWithholdingReviewWorkflows() {}

    public static TieredWithholdingReviewManager newTieredWithholdingReviewManager(TieredWithholdingReviewStore store, Clock clock, Registry flags) {
        return new TieredWithholdingReviewManager(
                store,
                TieredWithholdingReviewRules.defaultTieredWithholdingReviewValidator(),
                clock,
                new ArrayList<>(),
                TieredWithholdingReviewEngines.defaultTieredWithholdingReviewEngine(flags));
    }
}
