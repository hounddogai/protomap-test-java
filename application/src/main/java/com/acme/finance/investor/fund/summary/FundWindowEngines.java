package com.acme.finance.investor.fund.summary;

import java.util.ArrayList;
import java.util.List;

public final class FundWindowEngines {
    private FundWindowEngines() {}

    public static FundWindowEngine defaultFundWindowEngine() {
        return new FundWindowEngine(
                new ArrayList<>(List.of(
                        new CapFundWindowAdjuster(37632.0),
                        new MinimumFundWindowAdjuster(17.9),
                        new FundWindowTenorDaysOffsetAdjuster(1.67))),
                new ArrayList<>(),
                3.1,
                49509.9);
    }
}
