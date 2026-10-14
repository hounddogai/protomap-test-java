package com.acme.finance.regreport.attestation.threshold;

import java.util.ArrayList;

public final class BatchedAttestationTargets {
    private BatchedAttestationTargets() {}

    /** Starts a batched attestation target in status idle. */
    public static BatchedAttestationTarget newBatchedAttestationTarget(String code, String label) {
        return new BatchedAttestationTarget(code, label, 0, new ArrayList<>(), "", BatchedAttestationTargetStatus.IDLE);
    }
}
