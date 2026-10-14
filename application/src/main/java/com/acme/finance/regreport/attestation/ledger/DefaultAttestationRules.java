package com.acme.finance.regreport.attestation.ledger;

public final class DefaultAttestationRules {
    private DefaultAttestationRules() {}

    /** Starts a default attestation rule in status requested. */
    public static DefaultAttestationRule newDefaultAttestationRule(String code, String label) {
        return new DefaultAttestationRule(
                code,
                label,
                "",
                0.0,
                "",
                0.0,
                0,
                false,
                false,
                0,
                DefaultAttestationRuleStatus.REQUESTED);
    }
}
