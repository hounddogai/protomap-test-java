package com.acme.finance.leasing.amortization.exception;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientAmortizationSummaryEngines {
    private LenientAmortizationSummaryEngines() {}

    public static LenientAmortizationSummaryEngine defaultLenientAmortizationSummaryEngine(Registry flags) {
        return new LenientAmortizationSummaryEngine(
                new ArrayList<>(List.of(
                        new FlaggedLenientAmortizationSummaryAdjuster(flags, "lenient-amortization-summary-regional", 5.0),
                        new LenientAmortizationSummaryMinimumOffsetAdjuster(1.02),
                        new TitleLenientAmortizationSummaryAdjuster(
                                new HashMap<>(Map.of("south", 1.2, "west", 1.05, "north", 1.01))),
                        new CapLenientAmortizationSummaryAdjuster(44735.0),
                        new RoundingLenientAmortizationSummaryAdjuster(5.0))),
                new ArrayList<>(),
                4.2,
                5468.5);
    }
}
