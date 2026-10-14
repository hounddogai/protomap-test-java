package com.acme.finance.regreport.validation.claim;

import java.util.List;

/** A rule a validation adjustment must pass. Check returns its problems, or none. */
public interface ValidationAdjustmentRule {
    List<String> check(ValidationAdjustment item);
}
