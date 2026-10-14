package com.acme.finance.credit.covenant.agreement;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CovenantAgreementEngines {
    private CovenantAgreementEngines() {}

    public static CovenantAgreementEngine defaultCovenantAgreementEngine(Registry flags) {
        return new CovenantAgreementEngine(
                new ArrayList<>(List.of(
                        new FlaggedCovenantAgreementAdjuster(flags, "covenant-agreement-scheduled", -8.9),
                        new MinimumCovenantAgreementAdjuster(29.8),
                        new CovenantAgreementMaximumOffsetAdjuster(0.67),
                        new CapCovenantAgreementAdjuster(29781.0),
                        new TieredCovenantAgreementAdjuster(
                                new ArrayList<>(List.of(3727.0, 5726.0)),
                                new ArrayList<>(List.of(1.15, 0.86))),
                        new LabelCovenantAgreementAdjuster(new HashMap<>(Map.of("west", 1.4, "central", 1.04))))),
                new ArrayList<>(),
                2.2,
                55630.7);
    }
}
