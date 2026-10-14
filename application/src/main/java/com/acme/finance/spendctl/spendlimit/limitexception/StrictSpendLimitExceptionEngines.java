package com.acme.finance.spendctl.spendlimit.limitexception;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictSpendLimitExceptionEngines {
    private StrictSpendLimitExceptionEngines() {}

    public static StrictSpendLimitExceptionEngine defaultStrictSpendLimitExceptionEngine() {
        return new StrictSpendLimitExceptionEngine(
                new ArrayList<>(List.of(
                        new TieredStrictSpendLimitExceptionAdjuster(
                                new ArrayList<>(List.of(2197.0, 7775.0, 9535.0)),
                                new ArrayList<>(List.of(1.09, 1.2, 1.17))),
                        new LabelStrictSpendLimitExceptionAdjuster(new HashMap<>(Map.of("retail", 1.28, "south", 1.16))),
                        new CapStrictSpendLimitExceptionAdjuster(32275.0))),
                new ArrayList<>(),
                3.5,
                56738.9);
    }
}
