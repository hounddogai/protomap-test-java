package com.acme.finance.fpna.variance.bundle;

import java.util.List;

/** A rule a variance cycle must pass. Check returns its problems, or none. */
public interface VarianceCycleRule {
    List<String> check(VarianceCycle item);
}
