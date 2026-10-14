package com.acme.finance.regreport.validation.validationtemplate;

import java.util.List;

/** A rule a lenient validation adjustment must pass. Check returns its problems, or none. */
public interface LenientValidationAdjustmentRule {
    List<String> check(LenientValidationAdjustment item);
}
