package com.acme.finance.investor.nav.slot;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AdaptiveNavReviewWorkflows {
    private AdaptiveNavReviewWorkflows() {}

    public static AdaptiveNavReviewManager newAdaptiveNavReviewManager(AdaptiveNavReviewStore store, Clock clock, Registry flags) {
        return new AdaptiveNavReviewManager(
                store,
                AdaptiveNavReviewRules.defaultAdaptiveNavReviewValidator(),
                clock,
                new ArrayList<>(),
                AdaptiveNavReviewEngines.defaultAdaptiveNavReviewEngine(flags));
    }
}
