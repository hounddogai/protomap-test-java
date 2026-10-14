package com.acme.finance.credit.collateral.batch;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ScheduledCollateralNoticeEngines {
    private ScheduledCollateralNoticeEngines() {}

    public static ScheduledCollateralNoticeEngine defaultScheduledCollateralNoticeEngine(Registry flags) {
        return new ScheduledCollateralNoticeEngine(
                new ArrayList<>(List.of(
                        new PercentScheduledCollateralNoticeAdjuster(21.3),
                        new FlaggedScheduledCollateralNoticeAdjuster(flags, "scheduled-collateral-notice-weighted", 4.9),
                        new MinimumScheduledCollateralNoticeAdjuster(40.2))),
                new ArrayList<>(),
                0.7,
                27678.7);
    }
}
