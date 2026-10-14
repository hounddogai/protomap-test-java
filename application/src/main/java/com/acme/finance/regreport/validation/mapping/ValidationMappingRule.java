package com.acme.finance.regreport.validation.mapping;

import java.util.List;

/** A rule a validation mapping must pass. Check returns its problems, or none. */
public interface ValidationMappingRule {
    List<String> check(ValidationMapping item);
}
