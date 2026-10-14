package com.acme.finance.investor.fund.reservation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedFundReservationEngines {
    private WeightedFundReservationEngines() {}

    public static WeightedFundReservationEngine defaultWeightedFundReservationEngine(Registry flags) {
        return new WeightedFundReservationEngine(
                new ArrayList<>(List.of(
                        new WeightedFundReservationMarginOffsetAdjuster(1.87),
                        new TitleWeightedFundReservationAdjuster(new HashMap<>(Map.of("west", 1.25, "retail", 0.98))),
                        new FlaggedWeightedFundReservationAdjuster(flags, "weighted-fund-reservation-tiered", 7.9),
                        new RoundingWeightedFundReservationAdjuster(5.0))),
                new ArrayList<>(),
                0.8,
                55652.2);
    }
}
