package com.acme.finance.regreport.attestation.attestationclaim;

public final class BatchedAttestationBatches {
    private BatchedAttestationBatches() {}

    /** Starts a batched attestation batch in status planned. */
    public static BatchedAttestationBatch newBatchedAttestationBatch(String code, String name) {
        return new BatchedAttestationBatch(code, name, "", 0, 0.0, 0, BatchedAttestationBatchStatus.PLANNED);
    }
}
