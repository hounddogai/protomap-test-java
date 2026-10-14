package com.acme.finance.credit.creditline.score;

import java.util.ArrayList;
import java.util.List;

public final class CreditLineTierEngines {
    private CreditLineTierEngines() {}

    public static CreditLineTierEngine defaultCreditLineTierEngine() {
        return new CreditLineTierEngine(
                new ArrayList<>(List.of(
                        new CreditLineTierCapacityOffsetAdjuster(1.54),
                        new PercentCreditLineTierAdjuster(-19.6),
                        new MinimumCreditLineTierAdjuster(7.4))),
                new ArrayList<>(),
                4.5,
                63219.0);
    }
}
