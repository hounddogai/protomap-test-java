package com.acme.finance.regreport.attestation.baseline;

import java.util.List;

/** A rule a attestation group must pass. Check returns its problems, or none. */
public interface AttestationGroupRule {
    List<String> check(AttestationGroup item);
}
