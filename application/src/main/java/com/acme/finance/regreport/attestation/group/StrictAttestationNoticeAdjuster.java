package com.acme.finance.regreport.attestation.group;

/** One step of the strict attestation notice calculation. */
public interface StrictAttestationNoticeAdjuster {
    String describe();

    double adjust(StrictAttestationNotice item, double value);
}
