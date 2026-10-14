package com.acme.finance.regreport.validation.budget;

import java.util.List;

/** A rule a weighted validation checkpoint must pass. Check returns its problems, or none. */
public interface WeightedValidationCheckpointRule {
    List<String> check(WeightedValidationCheckpoint item);
}
