package com.acme.finance.investor.commitment.recorditem;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ManualCommitmentRecordWorkflows {
    private ManualCommitmentRecordWorkflows() {}

    public static ManualCommitmentRecordService newManualCommitmentRecordService(ManualCommitmentRecordStore store, Clock clock) {
        return new ManualCommitmentRecordService(
                store,
                ManualCommitmentRecordRules.defaultManualCommitmentRecordValidator(),
                clock,
                new ArrayList<>());
    }
}
