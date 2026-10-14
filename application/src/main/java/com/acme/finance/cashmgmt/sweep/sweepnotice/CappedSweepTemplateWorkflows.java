package com.acme.finance.cashmgmt.sweep.sweepnotice;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CappedSweepTemplateWorkflows {
    private CappedSweepTemplateWorkflows() {}

    public static CappedSweepTemplateManager newCappedSweepTemplateManager(CappedSweepTemplateStore store, Clock clock) {
        return new CappedSweepTemplateManager(
                store,
                CappedSweepTemplateRules.defaultCappedSweepTemplateValidator(),
                clock,
                new ArrayList<>());
    }
}
