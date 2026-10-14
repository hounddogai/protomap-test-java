package com.acme.finance.leasing.renewal.renewalschedule;

import java.util.ArrayList;
import java.util.List;

public final class RenewalQuotaEngines {
    private RenewalQuotaEngines() {}

    public static RenewalQuotaEngine defaultRenewalQuotaEngine() {
        return new RenewalQuotaEngine(
                new ArrayList<>(List.of(
                        new RenewalQuotaApprovalLimitOffsetAdjuster(0.73),
                        new MinimumRenewalQuotaAdjuster(34.9),
                        new CapRenewalQuotaAdjuster(15688.0),
                        new TieredRenewalQuotaAdjuster(
                                new ArrayList<>(List.of(3060.0, 6613.0, 7872.0, 9966.0)),
                                new ArrayList<>(List.of(1.11, 1.17, 1.19, 1.07))))),
                new ArrayList<>(),
                3.7,
                34911.3);
    }
}
