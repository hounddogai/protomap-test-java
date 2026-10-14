package com.acme.finance.regreport.validation.validationrequest;

import java.util.List;

/** A rule a regional validation variance must pass. Check returns its problems, or none. */
public interface RegionalValidationVarianceRule {
    List<String> check(RegionalValidationVariance item);
}
