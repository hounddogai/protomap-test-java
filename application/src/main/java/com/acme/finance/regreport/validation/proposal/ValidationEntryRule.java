package com.acme.finance.regreport.validation.proposal;

import java.util.List;

/** A rule a validation entry must pass. Check returns its problems, or none. */
public interface ValidationEntryRule {
    List<String> check(ValidationEntry item);
}
