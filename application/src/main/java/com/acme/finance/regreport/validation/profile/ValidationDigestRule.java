package com.acme.finance.regreport.validation.profile;

import java.util.List;

/** A rule a validation digest must pass. Check returns its problems, or none. */
public interface ValidationDigestRule {
    List<String> check(ValidationDigest item);
}
