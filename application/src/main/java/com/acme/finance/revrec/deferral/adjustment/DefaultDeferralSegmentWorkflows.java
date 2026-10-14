package com.acme.finance.revrec.deferral.adjustment;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class DefaultDeferralSegmentWorkflows {
    private DefaultDeferralSegmentWorkflows() {}

    public static DefaultDeferralSegmentManager newDefaultDeferralSegmentManager(DefaultDeferralSegmentStore store, Clock clock, Registry flags) {
        return new DefaultDeferralSegmentManager(
                store,
                DefaultDeferralSegmentRules.defaultDefaultDeferralSegmentValidator(),
                clock,
                new ArrayList<>(),
                DefaultDeferralSegmentEngines.defaultDefaultDeferralSegmentEngine(flags));
    }
}
