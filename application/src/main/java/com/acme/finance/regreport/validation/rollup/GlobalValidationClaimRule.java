package com.acme.finance.regreport.validation.rollup;

import java.util.List;

/** A rule a global validation claim must pass. Check returns its problems, or none. */
public interface GlobalValidationClaimRule {
    List<String> check(GlobalValidationClaim item);
}
