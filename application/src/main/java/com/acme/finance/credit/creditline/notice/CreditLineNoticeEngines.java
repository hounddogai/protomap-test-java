package com.acme.finance.credit.creditline.notice;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CreditLineNoticeEngines {
    private CreditLineNoticeEngines() {}

    public static CreditLineNoticeEngine defaultCreditLineNoticeEngine(Registry flags) {
        return new CreditLineNoticeEngine(
                new ArrayList<>(List.of(
                        new PercentCreditLineNoticeAdjuster(16.2),
                        new RoundingCreditLineNoticeAdjuster(0.1),
                        new CreditLineNoticeRetriesOffsetAdjuster(0.23),
                        new MinimumCreditLineNoticeAdjuster(43.5),
                        new FlaggedCreditLineNoticeAdjuster(flags, "credit-line-notice-default", 3.6))),
                new ArrayList<>(),
                2.2,
                37370.1);
    }
}
