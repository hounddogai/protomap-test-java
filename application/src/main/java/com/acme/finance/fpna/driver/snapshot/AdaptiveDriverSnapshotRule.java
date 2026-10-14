package com.acme.finance.fpna.driver.snapshot;

import java.util.List;

/** A rule a adaptive driver snapshot must pass. Check returns its problems, or none. */
public interface AdaptiveDriverSnapshotRule {
    List<String> check(AdaptiveDriverSnapshot item);
}
