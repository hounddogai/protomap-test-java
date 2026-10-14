package com.acme.finance.investor.fund.mapping;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class FundBaselineEngines {
    private FundBaselineEngines() {}

    public static FundBaselineEngine defaultFundBaselineEngine(Registry flags) {
        return new FundBaselineEngine(
                new ArrayList<>(List.of(
                        new CapFundBaselineAdjuster(28053.0),
                        new FundBaselineCeilingOffsetAdjuster(1.84),
                        new TieredFundBaselineAdjuster(
                                new ArrayList<>(List.of(4573.0, 5286.0, 8379.0)),
                                new ArrayList<>(List.of(1.04, 1.08, 1.01))),
                        new MinimumFundBaselineAdjuster(5.6),
                        new FlaggedFundBaselineAdjuster(flags, "fund-baseline-regional", -5.0))),
                new ArrayList<>(),
                3.4,
                54723.9);
    }
}
