package com.acme.finance.regreport.attestation.threshold;

import java.util.ArrayList;

public final class AttestationBundles {
    private AttestationBundles() {}

    /** Starts a attestation bundle in status new. */
    public static AttestationBundle newAttestationBundle(String code, String title) {
        return new AttestationBundle(code, title, 0.0, new ArrayList<>(), 0.0, AttestationBundleStatus.NEW);
    }
}
