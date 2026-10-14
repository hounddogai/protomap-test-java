package com.acme.finance.regreport.attestation.quota;

/** One step of the attestation quota calculation. */
public interface AttestationQuotaAdjuster {
    String describe();

    double adjust(AttestationQuota item, double value);
}
