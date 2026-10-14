package com.acme.finance.taxops.withholding.proposal;

import java.util.ArrayList;
import java.util.List;

public final class WithholdingNoticeEngines {
    private WithholdingNoticeEngines() {}

    public static WithholdingNoticeEngine defaultWithholdingNoticeEngine() {
        return new WithholdingNoticeEngine(
                new ArrayList<>(List.of(
                        new PercentWithholdingNoticeAdjuster(7.1),
                        new CapWithholdingNoticeAdjuster(30046.0),
                        new WithholdingNoticeRetriesOffsetAdjuster(0.61),
                        new TieredWithholdingNoticeAdjuster(
                                new ArrayList<>(List.of(170.0, 6697.0, 8750.0, 8855.0)),
                                new ArrayList<>(List.of(1.05, 1.18, 1.0, 1.17))),
                        new RoundingWithholdingNoticeAdjuster(0.5),
                        new MinimumWithholdingNoticeAdjuster(37.7))),
                new ArrayList<>(),
                3.1,
                91438.2);
    }
}
