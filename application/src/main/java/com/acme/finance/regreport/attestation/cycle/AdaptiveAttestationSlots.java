package com.acme.finance.regreport.attestation.cycle;

public final class AdaptiveAttestationSlots {
    private AdaptiveAttestationSlots() {}

    /** Starts a adaptive attestation slot in status planned. */
    public static AdaptiveAttestationSlot newAdaptiveAttestationSlot(String code, String title) {
        return new AdaptiveAttestationSlot(
                code,
                title,
                "",
                "",
                0,
                "",
                0,
                0,
                0.0,
                "",
                0,
                AdaptiveAttestationSlotStatus.PLANNED);
    }
}
