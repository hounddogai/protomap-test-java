package com.acme.finance.investor.fund.summary;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FundReservationEngines {
    private FundReservationEngines() {}

    public static FundReservationEngine defaultFundReservationEngine(Registry flags) {
        return new FundReservationEngine(
                new ArrayList<>(List.of(
                        new TieredFundReservationAdjuster(
                                new ArrayList<>(List.of(7824.0, 8001.0)),
                                new ArrayList<>(List.of(0.87, 0.89))),
                        new PercentFundReservationAdjuster(-4.8),
                        new UnitFundReservationAdjuster(new HashMap<>(Map.of("south", 1.1, "retail", 1.17))),
                        new FlaggedFundReservationAdjuster(flags, "fund-reservation-fallback", -5.0))),
                new ArrayList<>(),
                0.8,
                29141.1);
    }
}
