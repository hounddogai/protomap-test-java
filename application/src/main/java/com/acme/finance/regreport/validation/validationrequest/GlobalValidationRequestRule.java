package com.acme.finance.regreport.validation.validationrequest;

import java.util.List;

/** A rule a global validation request must pass. Check returns its problems, or none. */
public interface GlobalValidationRequestRule {
    List<String> check(GlobalValidationRequest item);
}
