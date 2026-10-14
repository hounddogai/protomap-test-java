package com.acme.finance.cashmgmt.bankstatement.milestone;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AdaptiveBankStatementRecordWorkflows {
    private AdaptiveBankStatementRecordWorkflows() {}

    public static AdaptiveBankStatementRecordCoordinator newAdaptiveBankStatementRecordCoordinator(AdaptiveBankStatementRecordStore store, Clock clock) {
        return new AdaptiveBankStatementRecordCoordinator(
                store,
                AdaptiveBankStatementRecordRules.defaultAdaptiveBankStatementRecordValidator(),
                clock,
                new ArrayList<>());
    }
}
