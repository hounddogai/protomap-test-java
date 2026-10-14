package com.acme.finance.taxops.provision.provisionprofile;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingProvisionAgreementEngines {
    private RollingProvisionAgreementEngines() {}

    public static RollingProvisionAgreementEngine defaultRollingProvisionAgreementEngine(Registry flags) {
        return new RollingProvisionAgreementEngine(
                new ArrayList<>(List.of(
                        new CapRollingProvisionAgreementAdjuster(18414.0),
                        new RegionRollingProvisionAgreementAdjuster(new HashMap<>(Map.of("east", 1.13))),
                        new FlaggedRollingProvisionAgreementAdjuster(flags, "rolling-provision-agreement-legacy", 5.7))),
                new ArrayList<>(),
                3.6,
                90167.3);
    }
}
