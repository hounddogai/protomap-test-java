package com.acme.finance.regreport.attestation.window;

public final class AttestationWindows {
    private AttestationWindows() {}

    /** Starts a attestation window in status idle. */
    public static AttestationWindow newAttestationWindow(String code, String title) {
        return new AttestationWindow(code, title, "", 0.0, 0.0, 0.0, AttestationWindowStatus.IDLE);
    }
}
