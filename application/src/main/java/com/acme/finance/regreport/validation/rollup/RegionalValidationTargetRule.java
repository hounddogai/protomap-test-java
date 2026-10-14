package com.acme.finance.regreport.validation.rollup;

import java.util.List;

/** A rule a regional validation target must pass. Check returns its problems, or none. */
public interface RegionalValidationTargetRule {
    List<String> check(RegionalValidationTarget item);
}
