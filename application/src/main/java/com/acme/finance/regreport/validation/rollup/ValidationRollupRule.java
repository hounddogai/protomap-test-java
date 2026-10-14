package com.acme.finance.regreport.validation.rollup;

import java.util.List;

/** A rule a validation rollup must pass. Check returns its problems, or none. */
public interface ValidationRollupRule {
    List<String> check(ValidationRollup item);
}
