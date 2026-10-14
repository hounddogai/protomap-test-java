package com.acme.finance.regreport.attestation.threshold;

import java.util.List;

/** A rule a attestation plan must pass. Check returns its problems, or none. */
public interface AttestationPlanRule {
    List<String> check(AttestationPlan item);
}
