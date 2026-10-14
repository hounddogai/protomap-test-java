package com.acme.finance.regreport.attestation.threshold;

public final class AttestationPlans {
    private AttestationPlans() {}

    /** Starts a attestation plan in status new. */
    public static AttestationPlan newAttestationPlan(String code, String name) {
        return new AttestationPlan(code, name, 0, 0, "", AttestationPlanStatus.NEW);
    }
}
