package com.acme.finance.regreport.validation.reservation;

import java.util.List;

/** A rule a adaptive validation rollup must pass. Check returns its problems, or none. */
public interface AdaptiveValidationRollupRule {
    List<String> check(AdaptiveValidationRollup item);
}
