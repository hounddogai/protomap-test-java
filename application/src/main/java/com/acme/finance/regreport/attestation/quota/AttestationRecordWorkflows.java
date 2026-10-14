package com.acme.finance.regreport.attestation.quota;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AttestationRecordWorkflows {
    private AttestationRecordWorkflows() {}

    public static AttestationRecordCoordinator newAttestationRecordCoordinator(AttestationRecordStore store, Clock clock) {
        return new AttestationRecordCoordinator(
                store,
                AttestationRecordRules.defaultAttestationRecordValidator(),
                clock,
                new ArrayList<>());
    }
}
