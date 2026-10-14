package com.acme.finance.fpna.variance.variancedraft;

import java.util.List;

/** A rule a fallback variance draft must pass. Check returns its problems, or none. */
public interface FallbackVarianceDraftRule {
    List<String> check(FallbackVarianceDraft item);
}
