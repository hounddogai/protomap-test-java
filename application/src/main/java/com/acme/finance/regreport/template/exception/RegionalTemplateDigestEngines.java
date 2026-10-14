package com.acme.finance.regreport.template.exception;

import java.util.ArrayList;
import java.util.List;

public final class RegionalTemplateDigestEngines {
    private RegionalTemplateDigestEngines() {}

    public static RegionalTemplateDigestEngine defaultRegionalTemplateDigestEngine() {
        return new RegionalTemplateDigestEngine(
                new ArrayList<>(List.of(
                        new RegionalTemplateDigestScoreOffsetAdjuster(0.25),
                        new MinimumRegionalTemplateDigestAdjuster(49.2),
                        new TieredRegionalTemplateDigestAdjuster(
                                new ArrayList<>(List.of(2845.0, 4826.0, 6016.0)),
                                new ArrayList<>(List.of(1.18, 1.04, 1.05))),
                        new CapRegionalTemplateDigestAdjuster(11674.0))),
                new ArrayList<>(),
                1.3,
                91871.6);
    }
}
