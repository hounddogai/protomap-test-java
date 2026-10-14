package com.acme.finance.closeops.elimination.draft;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class EliminationRecordWorkflows {
    private EliminationRecordWorkflows() {}

    public static EliminationRecordCoordinator newEliminationRecordCoordinator(EliminationRecordStore store, Clock clock) {
        return new EliminationRecordCoordinator(
                store,
                EliminationRecordRules.defaultEliminationRecordValidator(),
                clock,
                new ArrayList<>());
    }
}
