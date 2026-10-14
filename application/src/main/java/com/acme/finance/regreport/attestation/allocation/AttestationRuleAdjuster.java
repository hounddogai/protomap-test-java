package com.acme.finance.regreport.attestation.allocation;

/** One step of the attestation rule calculation. */
public interface AttestationRuleAdjuster {
    String describe();

    double adjust(AttestationRule item, double value);
}
