package com.acme.finance.regreport.attestation.allocation;

import java.util.List;

/** A rule a attestation target must pass. Check returns its problems, or none. */
public interface AttestationTargetRule {
    List<String> check(AttestationTarget item);
}
