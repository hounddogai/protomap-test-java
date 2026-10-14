package com.acme.finance.regreport.validation.request;

import java.util.List;

/** A rule a rolling validation mapping must pass. Check returns its problems, or none. */
public interface RollingValidationMappingRule {
    List<String> check(RollingValidationMapping item);
}
