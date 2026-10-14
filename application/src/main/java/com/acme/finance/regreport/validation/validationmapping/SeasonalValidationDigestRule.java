package com.acme.finance.regreport.validation.validationmapping;

import java.util.List;

/** A rule a seasonal validation digest must pass. Check returns its problems, or none. */
public interface SeasonalValidationDigestRule {
    List<String> check(SeasonalValidationDigest item);
}
