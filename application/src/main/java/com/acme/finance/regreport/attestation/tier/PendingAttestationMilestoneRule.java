package com.acme.finance.regreport.attestation.tier;

import java.util.List;

/** A rule a pending attestation milestone must pass. Check returns its problems, or none. */
public interface PendingAttestationMilestoneRule {
    List<String> check(PendingAttestationMilestone item);
}
