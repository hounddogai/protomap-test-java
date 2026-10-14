package com.acme.finance.fpna.variance.profile;

import java.util.List;

/** A rule a variance snapshot must pass. Check returns its problems, or none. */
public interface VarianceSnapshotRule {
    List<String> check(VarianceSnapshot item);
}
