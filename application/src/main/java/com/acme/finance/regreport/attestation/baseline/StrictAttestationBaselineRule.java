package com.acme.finance.regreport.attestation.baseline;

import java.util.List;

/** A rule a strict attestation baseline must pass. Check returns its problems, or none. */
public interface StrictAttestationBaselineRule {
    List<String> check(StrictAttestationBaseline item);
}
