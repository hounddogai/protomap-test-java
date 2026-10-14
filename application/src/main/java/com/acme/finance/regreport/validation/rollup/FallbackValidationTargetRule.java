package com.acme.finance.regreport.validation.rollup;

import java.util.List;

/** A rule a fallback validation target must pass. Check returns its problems, or none. */
public interface FallbackValidationTargetRule {
    List<String> check(FallbackValidationTarget item);
}
