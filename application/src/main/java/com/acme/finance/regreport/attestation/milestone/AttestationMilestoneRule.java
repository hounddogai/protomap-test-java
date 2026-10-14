package com.acme.finance.regreport.attestation.milestone;

import java.util.List;

/** A rule a attestation milestone must pass. Check returns its problems, or none. */
public interface AttestationMilestoneRule {
    List<String> check(AttestationMilestone item);
}
