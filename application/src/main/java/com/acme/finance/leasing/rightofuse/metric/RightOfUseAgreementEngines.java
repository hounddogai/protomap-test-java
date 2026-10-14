package com.acme.finance.leasing.rightofuse.metric;

import java.util.ArrayList;
import java.util.List;

public final class RightOfUseAgreementEngines {
    private RightOfUseAgreementEngines() {}

    public static RightOfUseAgreementEngine defaultRightOfUseAgreementEngine() {
        return new RightOfUseAgreementEngine(
                new ArrayList<>(List.of(
                        new CapRightOfUseAgreementAdjuster(5455.0),
                        new MinimumRightOfUseAgreementAdjuster(39.8),
                        new RoundingRightOfUseAgreementAdjuster(5.0),
                        new RightOfUseAgreementEndsAtOffsetAdjuster(0.05),
                        new TieredRightOfUseAgreementAdjuster(
                                new ArrayList<>(List.of(6484.0, 7204.0, 8099.0, 8959.0)),
                                new ArrayList<>(List.of(0.82, 1.15, 1.0, 0.84))))),
                new ArrayList<>(),
                0.1,
                48033.2);
    }
}
