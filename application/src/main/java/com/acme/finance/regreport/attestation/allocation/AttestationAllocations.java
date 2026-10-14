package com.acme.finance.regreport.attestation.allocation;

public final class AttestationAllocations {
    private AttestationAllocations() {}

    /** Starts a attestation allocation in status planned. */
    public static AttestationAllocation newAttestationAllocation(String code, String title) {
        return new AttestationAllocation(
                code,
                title,
                false,
                0,
                "",
                "",
                0,
                0.0,
                0.0,
                0,
                "",
                AttestationAllocationStatus.PLANNED);
    }
}
