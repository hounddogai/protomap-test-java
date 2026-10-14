package com.acme.finance.fpna.variance.draft;

import java.util.List;

/** A rule a rolling variance draft must pass. Check returns its problems, or none. */
public interface RollingVarianceDraftRule {
    List<String> check(RollingVarianceDraft item);
}
