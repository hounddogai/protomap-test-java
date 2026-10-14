package com.acme.finance.regreport.attestation.claim;

import java.util.List;

/** A rule a attestation segment must pass. Check returns its problems, or none. */
public interface AttestationSegmentRule {
    List<String> check(AttestationSegment item);
}
