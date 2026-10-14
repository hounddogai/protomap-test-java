package com.acme.finance.leasing.rightofuse.metric;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class SeasonalRightOfUseAuditEngines {
    private SeasonalRightOfUseAuditEngines() {}

    public static SeasonalRightOfUseAuditEngine defaultSeasonalRightOfUseAuditEngine(Registry flags) {
        return new SeasonalRightOfUseAuditEngine(
                new ArrayList<>(List.of(
                        new PercentSeasonalRightOfUseAuditAdjuster(20.0),
                        new MinimumSeasonalRightOfUseAuditAdjuster(43.1),
                        new SeasonalRightOfUseAuditApprovalLimitOffsetAdjuster(1.05),
                        new FlaggedSeasonalRightOfUseAuditAdjuster(flags, "seasonal-right-of-use-audit-tiered", -10.0))),
                new ArrayList<>(),
                4.2,
                67169.4);
    }
}
