package com.acme.finance.taxops.filing.segment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ScheduledFilingNoticeEngines {
    private ScheduledFilingNoticeEngines() {}

    public static ScheduledFilingNoticeEngine defaultScheduledFilingNoticeEngine(Registry flags) {
        return new ScheduledFilingNoticeEngine(
                new ArrayList<>(List.of(
                        new CapScheduledFilingNoticeAdjuster(26055.0),
                        new MinimumScheduledFilingNoticeAdjuster(10.1),
                        new FlaggedScheduledFilingNoticeAdjuster(flags, "scheduled-filing-notice-capped", -4.0))),
                new ArrayList<>(),
                4.5,
                33763.5);
    }
}
