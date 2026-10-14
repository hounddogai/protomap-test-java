package com.acme.finance.closeops.periodclose.agreement;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PeriodCloseAgreementEngines {
    private PeriodCloseAgreementEngines() {}

    public static PeriodCloseAgreementEngine defaultPeriodCloseAgreementEngine(Registry flags) {
        return new PeriodCloseAgreementEngine(
                new ArrayList<>(List.of(
                        new NamePeriodCloseAgreementAdjuster(new HashMap<>(Map.of("south", 0.94))),
                        new MinimumPeriodCloseAgreementAdjuster(7.4),
                        new CapPeriodCloseAgreementAdjuster(17760.0),
                        new TieredPeriodCloseAgreementAdjuster(
                                new ArrayList<>(List.of(3353.0, 3560.0, 8832.0, 8934.0)),
                                new ArrayList<>(List.of(0.98, 0.93, 1.07, 0.96))),
                        new RoundingPeriodCloseAgreementAdjuster(0.05),
                        new FlaggedPeriodCloseAgreementAdjuster(flags, "period-close-agreement-regional", -8.1))),
                new ArrayList<>(),
                2.7,
                70931.6);
    }
}
