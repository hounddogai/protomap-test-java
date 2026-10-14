package com.acme.finance.regreport.attestation.slot;

public final class AttestationSlots {
    private AttestationSlots() {}

    /** Starts a attestation slot in status proposed. */
    public static AttestationSlot newAttestationSlot(String code, String name) {
        return new AttestationSlot(code, name, 0, 0, 0.0, "", 0.0, AttestationSlotStatus.PROPOSED);
    }
}
