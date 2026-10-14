package com.acme.finance.credit.creditline.lineplan;

import java.util.ArrayList;
import java.util.List;

public final class CappedCreditLineOverrideEngines {
    private CappedCreditLineOverrideEngines() {}

    public static CappedCreditLineOverrideEngine defaultCappedCreditLineOverrideEngine() {
        return new CappedCreditLineOverrideEngine(
                new ArrayList<>(List.of(
                        new PercentCappedCreditLineOverrideAdjuster(-7.9),
                        new RoundingCappedCreditLineOverrideAdjuster(0.25),
                        new CapCappedCreditLineOverrideAdjuster(22116.0))),
                new ArrayList<>(),
                0.5,
                3783.0);
    }
}
