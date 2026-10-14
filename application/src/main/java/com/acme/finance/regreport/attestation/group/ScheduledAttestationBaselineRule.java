package com.acme.finance.regreport.attestation.group;

import java.util.List;

/** A rule a scheduled attestation baseline must pass. Check returns its problems, or none. */
public interface ScheduledAttestationBaselineRule {
    List<String> check(ScheduledAttestationBaseline item);
}
