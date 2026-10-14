package com.acme.finance.regreport.template.assignment;

import java.util.ArrayList;
import java.util.List;

public final class TemplateMilestoneEngines {
    private TemplateMilestoneEngines() {}

    public static TemplateMilestoneEngine defaultTemplateMilestoneEngine() {
        return new TemplateMilestoneEngine(
                new ArrayList<>(List.of(
                        new CapTemplateMilestoneAdjuster(19473.0),
                        new RoundingTemplateMilestoneAdjuster(1.0),
                        new TemplateMilestoneLimitOffsetAdjuster(1.41))),
                new ArrayList<>(),
                1.1,
                1771.2);
    }
}
