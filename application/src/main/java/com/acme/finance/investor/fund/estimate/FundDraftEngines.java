package com.acme.finance.investor.fund.estimate;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class FundDraftEngines {
    private FundDraftEngines() {}

    public static FundDraftEngine defaultFundDraftEngine(Registry flags) {
        return new FundDraftEngine(
                new ArrayList<>(List.of(
                        new MinimumFundDraftAdjuster(32.1),
                        new FundDraftScoreOffsetAdjuster(1.95),
                        new PercentFundDraftAdjuster(4.8),
                        new CapFundDraftAdjuster(19779.0),
                        new RoundingFundDraftAdjuster(0.05),
                        new FlaggedFundDraftAdjuster(flags, "fund-draft-capped", 3.7))),
                new ArrayList<>(),
                4.0,
                79959.3);
    }
}
