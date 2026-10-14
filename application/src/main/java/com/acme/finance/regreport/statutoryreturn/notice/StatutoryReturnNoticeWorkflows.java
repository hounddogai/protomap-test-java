package com.acme.finance.regreport.statutoryreturn.notice;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class StatutoryReturnNoticeWorkflows {
    private StatutoryReturnNoticeWorkflows() {}

    public static StatutoryReturnNoticeCoordinator newStatutoryReturnNoticeCoordinator(StatutoryReturnNoticeStore store, Clock clock) {
        return new StatutoryReturnNoticeCoordinator(
                store,
                StatutoryReturnNoticeRules.defaultStatutoryReturnNoticeValidator(),
                clock,
                new ArrayList<>());
    }
}
