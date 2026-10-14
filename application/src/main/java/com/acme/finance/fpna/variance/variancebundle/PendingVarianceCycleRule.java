package com.acme.finance.fpna.variance.variancebundle;

import java.util.List;

/** A rule a pending variance cycle must pass. Check returns its problems, or none. */
public interface PendingVarianceCycleRule {
    List<String> check(PendingVarianceCycle item);
}
