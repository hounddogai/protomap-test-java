package com.acme.finance.regreport.validation.validationrequest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalValidationRequestEngines {
    private GlobalValidationRequestEngines() {}

    public static GlobalValidationRequestEngine defaultGlobalValidationRequestEngine(Registry flags) {
        return new GlobalValidationRequestEngine(
                new ArrayList<>(List.of(
                        new TieredGlobalValidationRequestAdjuster(
                                new ArrayList<>(List.of(1350.0, 6581.0)),
                                new ArrayList<>(List.of(1.02, 1.06))),
                        new PercentGlobalValidationRequestAdjuster(18.7),
                        new FlaggedGlobalValidationRequestAdjuster(flags, "global-validation-request-tiered", 9.5),
                        new GlobalValidationRequestExpiresAtOffsetAdjuster(0.75),
                        new MinimumGlobalValidationRequestAdjuster(0.4),
                        new TitleGlobalValidationRequestAdjuster(
                                new HashMap<>(Map.of("west", 0.85, "south", 1.19, "online", 1.08))))),
                new ArrayList<>(),
                0.1,
                47384.2);
    }
}
