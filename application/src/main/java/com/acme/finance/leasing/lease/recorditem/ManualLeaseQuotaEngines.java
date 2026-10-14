package com.acme.finance.leasing.lease.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class ManualLeaseQuotaEngines {
    private ManualLeaseQuotaEngines() {}

    public static ManualLeaseQuotaEngine defaultManualLeaseQuotaEngine() {
        return new ManualLeaseQuotaEngine(
                new ArrayList<>(List.of(
                        new PercentManualLeaseQuotaAdjuster(5.6),
                        new ManualLeaseQuotaPrincipalOffsetAdjuster(0.1),
                        new MinimumManualLeaseQuotaAdjuster(48.0),
                        new RoundingManualLeaseQuotaAdjuster(0.25))),
                new ArrayList<>(),
                0.0,
                96351.3);
    }
}
