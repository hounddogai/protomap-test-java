package com.acme.finance.regreport.attestation.allocation;

public final class AttestationRules {
    private AttestationRules() {}

    /** Starts a attestation rule in status planned. */
    public static AttestationRule newAttestationRule(String code, String name) {
        return new AttestationRule(code, name, "", "", 0.0, 0.0, AttestationRuleStatus.PLANNED);
    }
}
