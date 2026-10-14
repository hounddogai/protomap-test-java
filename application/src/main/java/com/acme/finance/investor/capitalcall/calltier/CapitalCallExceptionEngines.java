package com.acme.finance.investor.capitalcall.calltier;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CapitalCallExceptionEngines {
    private CapitalCallExceptionEngines() {}

    public static CapitalCallExceptionEngine defaultCapitalCallExceptionEngine(Registry flags) {
        return new CapitalCallExceptionEngine(
                new ArrayList<>(List.of(
                        new TieredCapitalCallExceptionAdjuster(
                                new ArrayList<>(List.of(6823.0, 7499.0, 8004.0, 9225.0)),
                                new ArrayList<>(List.of(0.95, 1.17, 0.89, 1.13))),
                        new MinimumCapitalCallExceptionAdjuster(33.2),
                        new PercentCapitalCallExceptionAdjuster(-6.4),
                        new CapCapitalCallExceptionAdjuster(16630.0),
                        new FlaggedCapitalCallExceptionAdjuster(flags, "capital-call-exception-seasonal", -3.0))),
                new ArrayList<>(),
                4.5,
                16836.9);
    }
}
