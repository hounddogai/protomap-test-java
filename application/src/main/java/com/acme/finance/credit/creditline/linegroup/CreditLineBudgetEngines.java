package com.acme.finance.credit.creditline.linegroup;

import java.util.ArrayList;
import java.util.List;

public final class CreditLineBudgetEngines {
    private CreditLineBudgetEngines() {}

    public static CreditLineBudgetEngine defaultCreditLineBudgetEngine() {
        return new CreditLineBudgetEngine(
                new ArrayList<>(List.of(
                        new RoundingCreditLineBudgetAdjuster(1.0),
                        new TieredCreditLineBudgetAdjuster(
                                new ArrayList<>(List.of(6906.0, 7343.0, 7749.0)),
                                new ArrayList<>(List.of(0.89, 0.83, 0.97))),
                        new CapCreditLineBudgetAdjuster(23901.0))),
                new ArrayList<>(),
                0.1,
                78388.9);
    }
}
