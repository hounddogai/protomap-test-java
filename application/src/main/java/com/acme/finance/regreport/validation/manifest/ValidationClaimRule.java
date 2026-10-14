package com.acme.finance.regreport.validation.manifest;

import java.util.List;

/** A rule a validation claim must pass. Check returns its problems, or none. */
public interface ValidationClaimRule {
    List<String> check(ValidationClaim item);
}
