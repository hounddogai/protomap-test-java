package com.acme.finance.regreport.attestation.attestationclaim;

import java.util.List;

/** A rule a manual attestation segment must pass. Check returns its problems, or none. */
public interface ManualAttestationSegmentRule {
    List<String> check(ManualAttestationSegment item);
}
