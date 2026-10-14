package com.acme.finance.regreport.attestation.threshold;

/** One step of the attestation plan calculation. */
public interface AttestationPlanAdjuster {
    String describe();

    double adjust(AttestationPlan item, double value);
}
