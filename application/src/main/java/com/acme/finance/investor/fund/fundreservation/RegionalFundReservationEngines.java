package com.acme.finance.investor.fund.fundreservation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RegionalFundReservationEngines {
    private RegionalFundReservationEngines() {}

    public static RegionalFundReservationEngine defaultRegionalFundReservationEngine(Registry flags) {
        return new RegionalFundReservationEngine(
                new ArrayList<>(List.of(
                        new CapRegionalFundReservationAdjuster(44606.0),
                        new MinimumRegionalFundReservationAdjuster(13.6),
                        new TieredRegionalFundReservationAdjuster(
                                new ArrayList<>(List.of(6213.0, 8005.0)),
                                new ArrayList<>(List.of(0.96, 0.97))),
                        new RoundingRegionalFundReservationAdjuster(0.05),
                        new FlaggedRegionalFundReservationAdjuster(flags, "regional-fund-reservation-lenient", -3.8))),
                new ArrayList<>(),
                1.3,
                24410.8);
    }
}
