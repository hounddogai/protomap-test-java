package com.acme.finance.revrec.deferral.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class ManualDeferralClaimEngines {
    private ManualDeferralClaimEngines() {}

    public static ManualDeferralClaimEngine defaultManualDeferralClaimEngine() {
        return new ManualDeferralClaimEngine(
                new ArrayList<>(List.of(
                        new MinimumManualDeferralClaimAdjuster(21.3),
                        new CapManualDeferralClaimAdjuster(34400.0),
                        new RoundingManualDeferralClaimAdjuster(1.0))),
                new ArrayList<>(),
                2.1,
                92102.5);
    }
}
