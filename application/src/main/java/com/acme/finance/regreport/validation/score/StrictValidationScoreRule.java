package com.acme.finance.regreport.validation.score;

import java.util.List;

/** A rule a strict validation score must pass. Check returns its problems, or none. */
public interface StrictValidationScoreRule {
    List<String> check(StrictValidationScore item);
}
