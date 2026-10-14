package com.acme.finance.regreport.attestation.mapping;

/** One step of the strict attestation quota calculation. */
public interface StrictAttestationQuotaFactor {
    String describe();

    double adjust(StrictAttestationQuota item, double value);
}
