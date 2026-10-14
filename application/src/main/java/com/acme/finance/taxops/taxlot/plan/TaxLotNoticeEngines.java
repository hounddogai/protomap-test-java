package com.acme.finance.taxops.taxlot.plan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TaxLotNoticeEngines {
    private TaxLotNoticeEngines() {}

    public static TaxLotNoticeEngine defaultTaxLotNoticeEngine() {
        return new TaxLotNoticeEngine(
                new ArrayList<>(List.of(
                        new TaxLotNoticeWindowDaysOffsetAdjuster(0.5),
                        new TieredTaxLotNoticeAdjuster(
                                new ArrayList<>(List.of(5730.0, 7763.0, 9125.0, 9904.0)),
                                new ArrayList<>(List.of(1.0, 1.16, 0.85, 1.18))),
                        new ChannelTaxLotNoticeAdjuster(new HashMap<>(Map.of("north", 0.83))))),
                new ArrayList<>(),
                3.1,
                4612.8);
    }
}
