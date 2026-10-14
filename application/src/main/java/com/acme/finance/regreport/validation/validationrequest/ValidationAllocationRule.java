package com.acme.finance.regreport.validation.validationrequest;

import java.util.List;

/** A rule a validation allocation must pass. Check returns its problems, or none. */
public interface ValidationAllocationRule {
    List<String> check(ValidationAllocation item);
}
