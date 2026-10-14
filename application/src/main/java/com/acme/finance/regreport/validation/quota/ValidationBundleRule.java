package com.acme.finance.regreport.validation.quota;

import java.util.List;

/** A rule a validation bundle must pass. Check returns its problems, or none. */
public interface ValidationBundleRule {
    List<String> check(ValidationBundle item);
}
