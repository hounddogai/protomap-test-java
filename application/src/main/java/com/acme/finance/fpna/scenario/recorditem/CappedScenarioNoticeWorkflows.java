package com.acme.finance.fpna.scenario.recorditem;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CappedScenarioNoticeWorkflows {
    private CappedScenarioNoticeWorkflows() {}

    public static CappedScenarioNoticeService newCappedScenarioNoticeService(CappedScenarioNoticeStore store, Clock clock) {
        return new CappedScenarioNoticeService(
                store,
                CappedScenarioNoticeRules.defaultCappedScenarioNoticeValidator(),
                clock,
                new ArrayList<>());
    }
}
