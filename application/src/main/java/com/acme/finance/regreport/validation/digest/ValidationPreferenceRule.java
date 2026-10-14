package com.acme.finance.regreport.validation.digest;

import java.util.List;

/** A rule a validation preference must pass. Check returns its problems, or none. */
public interface ValidationPreferenceRule {
    List<String> check(ValidationPreference item);
}
