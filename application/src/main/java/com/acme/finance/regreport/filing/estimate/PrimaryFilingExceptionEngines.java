package com.acme.finance.regreport.filing.estimate;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PrimaryFilingExceptionEngines {
    private PrimaryFilingExceptionEngines() {}

    public static PrimaryFilingExceptionEngine defaultPrimaryFilingExceptionEngine(Registry flags) {
        return new PrimaryFilingExceptionEngine(
                new ArrayList<>(List.of(
                        new CapPrimaryFilingExceptionAdjuster(19758.0),
                        new PercentPrimaryFilingExceptionAdjuster(8.2),
                        new RoundingPrimaryFilingExceptionAdjuster(0.05),
                        new FlaggedPrimaryFilingExceptionAdjuster(flags, "primary-filing-exception-lenient", -4.6))),
                new ArrayList<>(),
                4.4,
                13602.9);
    }
}
