package com.acme.finance.taxops.provision.agreement;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class FallbackProvisionAgreementEngines {
    private FallbackProvisionAgreementEngines() {}

    public static FallbackProvisionAgreementEngine defaultFallbackProvisionAgreementEngine(Registry flags) {
        return new FallbackProvisionAgreementEngine(
                new ArrayList<>(List.of(
                        new RoundingFallbackProvisionAgreementAdjuster(0.5),
                        new TieredFallbackProvisionAgreementAdjuster(
                                new ArrayList<>(List.of(1299.0, 6442.0, 8091.0)),
                                new ArrayList<>(List.of(0.87, 0.91, 0.95))),
                        new MinimumFallbackProvisionAgreementAdjuster(5.2),
                        new PercentFallbackProvisionAgreementAdjuster(5.7),
                        new FlaggedFallbackProvisionAgreementAdjuster(flags, "fallback-provision-agreement-batched", -0.8),
                        new FallbackProvisionAgreementExposureOffsetAdjuster(1.19))),
                new ArrayList<>(),
                3.6,
                67227.3);
    }
}
