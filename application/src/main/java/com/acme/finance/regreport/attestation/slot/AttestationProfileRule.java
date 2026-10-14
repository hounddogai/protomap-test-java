package com.acme.finance.regreport.attestation.slot;

import java.util.List;

/** A rule a attestation profile must pass. Check returns its problems, or none. */
public interface AttestationProfileRule {
    List<String> check(AttestationProfile item);
}
