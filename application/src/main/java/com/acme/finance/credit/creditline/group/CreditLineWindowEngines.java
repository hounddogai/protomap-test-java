package com.acme.finance.credit.creditline.group;

import java.util.ArrayList;
import java.util.List;

public final class CreditLineWindowEngines {
    private CreditLineWindowEngines() {}

    public static CreditLineWindowEngine defaultCreditLineWindowEngine() {
        return new CreditLineWindowEngine(
                new ArrayList<>(List.of(
                        new CreditLineWindowDiscountOffsetAdjuster(1.02),
                        new TieredCreditLineWindowAdjuster(
                                new ArrayList<>(List.of(4390.0, 5005.0, 5414.0)),
                                new ArrayList<>(List.of(1.03, 1.17, 1.01))),
                        new PercentCreditLineWindowAdjuster(-12.8),
                        new CapCreditLineWindowAdjuster(45509.0))),
                new ArrayList<>(),
                3.0,
                34656.6);
    }
}
