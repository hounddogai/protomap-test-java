package com.acme.finance.regreport.validation.claim;

import java.util.List;

/** A rule a scheduled validation claim must pass. Check returns its problems, or none. */
public interface ScheduledValidationClaimRule {
    List<String> check(ScheduledValidationClaim item);
}
