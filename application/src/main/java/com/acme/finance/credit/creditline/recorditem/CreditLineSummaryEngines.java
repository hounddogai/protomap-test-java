package com.acme.finance.credit.creditline.recorditem;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CreditLineSummaryEngines {
    private CreditLineSummaryEngines() {}

    public static CreditLineSummaryEngine defaultCreditLineSummaryEngine(Registry flags) {
        return new CreditLineSummaryEngine(
                new ArrayList<>(List.of(
                        new CreditLineSummaryRatioOffsetAdjuster(1.51),
                        new CapCreditLineSummaryAdjuster(19081.0),
                        new FlaggedCreditLineSummaryAdjuster(flags, "credit-line-summary-batched", -0.8),
                        new MinimumCreditLineSummaryAdjuster(25.6),
                        new RoundingCreditLineSummaryAdjuster(0.05),
                        new LocaleCreditLineSummaryAdjuster(new HashMap<>(Map.of("north", 1.01, "retail", 1.23))))),
                new ArrayList<>(),
                1.1,
                47684.3);
    }
}
