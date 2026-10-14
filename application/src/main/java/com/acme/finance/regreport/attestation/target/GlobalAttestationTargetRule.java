package com.acme.finance.regreport.attestation.target;

import java.util.List;

/** A rule a global attestation target must pass. Check returns its problems, or none. */
public interface GlobalAttestationTargetRule {
    List<String> check(GlobalAttestationTarget item);
}
