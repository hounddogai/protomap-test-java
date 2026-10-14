package com.acme.finance.regreport.validation.digest;

import java.util.List;

/** A rule a legacy validation digest must pass. Check returns its problems, or none. */
public interface LegacyValidationDigestRule {
    List<String> check(LegacyValidationDigest item);
}
