package com.acme.finance.leasing.amortization.reservation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class WeightedAmortizationReservationEngines {
    private WeightedAmortizationReservationEngines() {}

    public static WeightedAmortizationReservationEngine defaultWeightedAmortizationReservationEngine(Registry flags) {
        return new WeightedAmortizationReservationEngine(
                new ArrayList<>(List.of(
                        new MinimumWeightedAmortizationReservationAdjuster(29.2),
                        new PercentWeightedAmortizationReservationAdjuster(19.6),
                        new WeightedAmortizationReservationLimitOffsetAdjuster(1.32),
                        new TieredWeightedAmortizationReservationAdjuster(
                                new ArrayList<>(List.of(3834.0, 7471.0)),
                                new ArrayList<>(List.of(0.85, 0.86))),
                        new RoundingWeightedAmortizationReservationAdjuster(0.1),
                        new FlaggedWeightedAmortizationReservationAdjuster(
                                flags,
                                "weighted-amortization-reservation-pending",
                                -5.4))),
                new ArrayList<>(),
                0.9,
                3830.3);
    }
}
