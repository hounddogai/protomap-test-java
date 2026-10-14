package com.acme.finance.regreport.validation.target;

import java.util.List;

/** A rule a validation tier must pass. Check returns its problems, or none. */
public interface ValidationTierRule {
    List<String> check(ValidationTier item);
}
