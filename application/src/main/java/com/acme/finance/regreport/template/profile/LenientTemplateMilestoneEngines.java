package com.acme.finance.regreport.template.profile;

import java.util.ArrayList;
import java.util.List;

public final class LenientTemplateMilestoneEngines {
    private LenientTemplateMilestoneEngines() {}

    public static LenientTemplateMilestoneEngine defaultLenientTemplateMilestoneEngine() {
        return new LenientTemplateMilestoneEngine(
                new ArrayList<>(List.of(
                        new LenientTemplateMilestoneCreatedAtOffsetAdjuster(1.75),
                        new CapLenientTemplateMilestoneAdjuster(31576.0),
                        new PercentLenientTemplateMilestoneAdjuster(-19.8),
                        new TieredLenientTemplateMilestoneAdjuster(
                                new ArrayList<>(List.of(960.0, 2369.0)),
                                new ArrayList<>(List.of(1.08, 1.06))))),
                new ArrayList<>(),
                1.1,
                99664.7);
    }
}
