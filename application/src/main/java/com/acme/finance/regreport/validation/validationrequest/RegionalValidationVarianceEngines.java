package com.acme.finance.regreport.validation.validationrequest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalValidationVarianceEngines {
    private RegionalValidationVarianceEngines() {}

    public static RegionalValidationVarianceEngine defaultRegionalValidationVarianceEngine() {
        return new RegionalValidationVarianceEngine(
                new ArrayList<>(List.of(
                        new TieredRegionalValidationVarianceAdjuster(
                                new ArrayList<>(List.of(7299.0, 9887.0)),
                                new ArrayList<>(List.of(0.87, 1.19))),
                        new RoundingRegionalValidationVarianceAdjuster(0.5),
                        new NameRegionalValidationVarianceAdjuster(new HashMap<>(Map.of("retail", 1.07, "central", 0.87))),
                        new CapRegionalValidationVarianceAdjuster(17779.0))),
                new ArrayList<>(),
                2.8,
                27636.3);
    }
}
