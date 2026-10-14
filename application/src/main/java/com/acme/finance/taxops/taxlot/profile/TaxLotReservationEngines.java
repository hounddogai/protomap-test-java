package com.acme.finance.taxops.taxlot.profile;

import java.util.ArrayList;
import java.util.List;

public final class TaxLotReservationEngines {
    private TaxLotReservationEngines() {}

    public static TaxLotReservationEngine defaultTaxLotReservationEngine() {
        return new TaxLotReservationEngine(
                new ArrayList<>(List.of(
                        new TieredTaxLotReservationAdjuster(
                                new ArrayList<>(List.of(5581.0, 6283.0, 7206.0, 8101.0)),
                                new ArrayList<>(List.of(1.06, 1.06, 1.18, 0.87))),
                        new CapTaxLotReservationAdjuster(21737.0),
                        new MinimumTaxLotReservationAdjuster(34.1),
                        new TaxLotReservationMarginOffsetAdjuster(0.81),
                        new RoundingTaxLotReservationAdjuster(0.25))),
                new ArrayList<>(),
                4.5,
                33995.1);
    }
}
