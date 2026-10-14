package com.acme.finance.investor.nav.threshold;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class NavTemplateEngines {
    private NavTemplateEngines() {}

    public static NavTemplateEngine defaultNavTemplateEngine(Registry flags) {
        return new NavTemplateEngine(
                new ArrayList<>(List.of(
                        new MinimumNavTemplateAdjuster(8.6),
                        new FlaggedNavTemplateAdjuster(flags, "nav-template-default", -3.2),
                        new TieredNavTemplateAdjuster(
                                new ArrayList<>(List.of(2064.0, 3198.0, 6315.0, 8892.0)),
                                new ArrayList<>(List.of(1.09, 1.08, 1.0, 0.86))))),
                new ArrayList<>(),
                0.9,
                81047.3);
    }
}
