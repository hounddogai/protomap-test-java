package com.acme.finance.regreport.validation.segment;

import java.util.List;

/** A rule a validation baseline must pass. Check returns its problems, or none. */
public interface ValidationBaselineRule {
    List<String> check(ValidationBaseline item);
}
