package com.acme.finance.revrec.deferral.tier;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CappedDeferralTierWorkflows {
    private CappedDeferralTierWorkflows() {}

    public static CappedDeferralTierCoordinator newCappedDeferralTierCoordinator(CappedDeferralTierStore store, Clock clock) {
        return new CappedDeferralTierCoordinator(
                store,
                CappedDeferralTierRules.defaultCappedDeferralTierValidator(),
                clock,
                new ArrayList<>());
    }
}
