package com.acme.finance.credit.limitbreach.breachgroup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredLimitBreachGroupEngines {
    private TieredLimitBreachGroupEngines() {}

    public static TieredLimitBreachGroupEngine defaultTieredLimitBreachGroupEngine() {
        return new TieredLimitBreachGroupEngine(
                new ArrayList<>(List.of(
                        new RoundingTieredLimitBreachGroupAdjuster(0.5),
                        new CountryTieredLimitBreachGroupAdjuster(new HashMap<>(Map.of("north", 0.88))),
                        new TieredTieredLimitBreachGroupAdjuster(
                                new ArrayList<>(List.of(8536.0, 8884.0, 9600.0)),
                                new ArrayList<>(List.of(1.09, 0.8, 0.97))))),
                new ArrayList<>(),
                4.5,
                6540.0);
    }
}
