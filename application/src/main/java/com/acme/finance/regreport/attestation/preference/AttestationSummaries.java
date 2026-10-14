package com.acme.finance.regreport.attestation.preference;

public final class AttestationSummaries {
    private AttestationSummaries() {}

    /** Starts a attestation summary in status created. */
    public static AttestationSummary newAttestationSummary(String code, String name) {
        return new AttestationSummary(code, name, 0, 0.0, "", 0, 0.0, "", AttestationSummaryStatus.CREATED);
    }
}
