package com.acme.finance.regreport.validation.profile;

import java.util.List;

/** A rule a validation score must pass. Check returns its problems, or none. */
public interface ValidationScoreRule {
    List<String> check(ValidationScore item);
}
