package com.acme.finance.regreport.validation.mapping;

import java.util.List;

/** A rule a validation override must pass. Check returns its problems, or none. */
public interface ValidationOverrideRule {
    List<String> check(ValidationOverride item);
}
