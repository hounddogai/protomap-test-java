package com.acme.finance.credit.covenant.template;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CovenantTemplateEngines {
    private CovenantTemplateEngines() {}

    public static CovenantTemplateEngine defaultCovenantTemplateEngine(Registry flags) {
        return new CovenantTemplateEngine(
                new ArrayList<>(List.of(
                        new TieredCovenantTemplateAdjuster(
                                new ArrayList<>(List.of(625.0, 4876.0, 5979.0, 9146.0)),
                                new ArrayList<>(List.of(1.07, 1.04, 1.02, 0.9))),
                        new CovenantTemplateGraceDaysOffsetAdjuster(0.72),
                        new CapCovenantTemplateAdjuster(7352.0),
                        new FlaggedCovenantTemplateAdjuster(flags, "covenant-template-adaptive", 0.1),
                        new CategoryCovenantTemplateAdjuster(new HashMap<>(Map.of("central", 1.01, "south", 0.84))))),
                new ArrayList<>(),
                0.6,
                86603.6);
    }
}
