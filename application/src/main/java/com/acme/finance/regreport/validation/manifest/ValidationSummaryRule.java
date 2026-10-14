package com.acme.finance.regreport.validation.manifest;

import java.util.List;

/** A rule a validation summary must pass. Check returns its problems, or none. */
public interface ValidationSummaryRule {
    List<String> check(ValidationSummary item);
}
