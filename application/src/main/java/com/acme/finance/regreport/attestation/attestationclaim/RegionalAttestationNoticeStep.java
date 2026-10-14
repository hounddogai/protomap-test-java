package com.acme.finance.regreport.attestation.attestationclaim;

/** One step of the regional attestation notice calculation. */
public interface RegionalAttestationNoticeStep {
    String describe();

    double adjust(RegionalAttestationNotice item, double value);
}
