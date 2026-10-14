package com.acme.finance.leasing.paymentschedule.proposal;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryPaymentScheduleRollupEngines {
    private PrimaryPaymentScheduleRollupEngines() {}

    public static PrimaryPaymentScheduleRollupEngine defaultPrimaryPaymentScheduleRollupEngine() {
        return new PrimaryPaymentScheduleRollupEngine(
                new ArrayList<>(List.of(
                        new CapPrimaryPaymentScheduleRollupAdjuster(31237.0),
                        new TieredPrimaryPaymentScheduleRollupAdjuster(
                                new ArrayList<>(List.of(1025.0, 3347.0, 6498.0)),
                                new ArrayList<>(List.of(0.85, 0.91, 0.97))),
                        new PrimaryPaymentScheduleRollupTaxRateOffsetAdjuster(1.29),
                        new MinimumPrimaryPaymentScheduleRollupAdjuster(34.9),
                        new RoundingPrimaryPaymentScheduleRollupAdjuster(1.0))),
                new ArrayList<>(),
                4.0,
                84962.6);
    }
}
