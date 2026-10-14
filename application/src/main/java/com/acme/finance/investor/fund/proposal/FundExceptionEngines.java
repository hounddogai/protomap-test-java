package com.acme.finance.investor.fund.proposal;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class FundExceptionEngines {
    private FundExceptionEngines() {}

    public static FundExceptionEngine defaultFundExceptionEngine(Registry flags) {
        return new FundExceptionEngine(
                new ArrayList<>(List.of(
                        new FlaggedFundExceptionAdjuster(flags, "fund-exception-rolling", 1.9),
                        new TieredFundExceptionAdjuster(
                                new ArrayList<>(List.of(8290.0, 8810.0)),
                                new ArrayList<>(List.of(0.99, 1.05))),
                        new CapFundExceptionAdjuster(25548.0),
                        new MinimumFundExceptionAdjuster(12.4))),
                new ArrayList<>(),
                1.2,
                68816.5);
    }
}
