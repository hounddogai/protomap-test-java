package com.acme.finance.regreport.validation.proposal;

import java.util.List;

/** A rule a validation cycle must pass. Check returns its problems, or none. */
public interface ValidationCycleRule {
    List<String> check(ValidationCycle item);
}
