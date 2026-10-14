package com.acme.finance.regreport.attestation.quota;

/** One step of the capped attestation notice calculation. */
public interface CappedAttestationNoticeAdjuster {
    String describe();

    double adjust(CappedAttestationNotice item, double value);
}
