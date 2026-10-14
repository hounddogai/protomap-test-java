package com.acme.finance.taxops.provision.provisionprofile;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PendingProvisionProfileEngines {
    private PendingProvisionProfileEngines() {}

    public static PendingProvisionProfileEngine defaultPendingProvisionProfileEngine(Registry flags) {
        return new PendingProvisionProfileEngine(
                new ArrayList<>(List.of(
                        new RoundingPendingProvisionProfileAdjuster(5.0),
                        new FlaggedPendingProvisionProfileAdjuster(flags, "pending-provision-profile-manual", 5.1),
                        new PendingProvisionProfileScoreOffsetAdjuster(1.2),
                        new CapPendingProvisionProfileAdjuster(3914.0))),
                new ArrayList<>(),
                2.6,
                71254.7);
    }
}
