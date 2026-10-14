package com.acme.finance.leasing.lease.agreement;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LeaseAgreementEngines {
    private LeaseAgreementEngines() {}

    public static LeaseAgreementEngine defaultLeaseAgreementEngine(Registry flags) {
        return new LeaseAgreementEngine(
                new ArrayList<>(List.of(
                        new CapLeaseAgreementAdjuster(11175.0),
                        new PercentLeaseAgreementAdjuster(4.3),
                        new NameLeaseAgreementAdjuster(new HashMap<>(Map.of("north", 1.26, "retail", 1.03, "west", 1.4))),
                        new LeaseAgreementBookingDateOffsetAdjuster(1.18),
                        new FlaggedLeaseAgreementAdjuster(flags, "lease-agreement-tiered", -9.3),
                        new RoundingLeaseAgreementAdjuster(0.25))),
                new ArrayList<>(),
                1.4,
                91025.1);
    }
}
