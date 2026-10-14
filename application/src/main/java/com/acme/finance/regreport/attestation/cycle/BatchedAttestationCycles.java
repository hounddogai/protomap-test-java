package com.acme.finance.regreport.attestation.cycle;

public final class BatchedAttestationCycles {
    private BatchedAttestationCycles() {}

    /** Starts a batched attestation cycle in status open. */
    public static BatchedAttestationCycle newBatchedAttestationCycle(String code, String label) {
        return new BatchedAttestationCycle(
                code,
                label,
                false,
                false,
                0,
                "",
                "",
                0.0,
                BatchedAttestationCycleStatus.OPEN);
    }
}
