package com.acme.finance.cashmgmt.cashposition.positiondraft;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CashPositionMappingEngines {
    private CashPositionMappingEngines() {}

    public static CashPositionMappingEngine defaultCashPositionMappingEngine(Registry flags) {
        return new CashPositionMappingEngine(
                new ArrayList<>(List.of(
                        new RoundingCashPositionMappingAdjuster(0.5),
                        new CapCashPositionMappingAdjuster(35781.0),
                        new FlaggedCashPositionMappingAdjuster(flags, "cash-position-mapping-default", 5.1),
                        new MinimumCashPositionMappingAdjuster(8.0),
                        new TieredCashPositionMappingAdjuster(
                                new ArrayList<>(List.of(1323.0, 7194.0)),
                                new ArrayList<>(List.of(0.83, 1.09))))),
                new ArrayList<>(),
                0.1,
                49819.2);
    }
}
