package com.acme.finance.revrec.deferral.review;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PrimaryDeferralTierWorkflows {
    private PrimaryDeferralTierWorkflows() {}

    public static PrimaryDeferralTierCoordinator newPrimaryDeferralTierCoordinator(PrimaryDeferralTierStore store, Clock clock) {
        return new PrimaryDeferralTierCoordinator(
                store,
                PrimaryDeferralTierRules.defaultPrimaryDeferralTierValidator(),
                clock,
                new ArrayList<>(),
                PrimaryDeferralTierEngines.defaultPrimaryDeferralTierEngine());
    }
}
