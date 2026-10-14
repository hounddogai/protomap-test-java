package com.acme.finance.regreport.statutoryreturn.snapshot;

import java.util.List;

/** A rule a statutory return snapshot must pass. Check returns its problems, or none. */
public interface StatutoryReturnSnapshotRule {
    List<String> check(StatutoryReturnSnapshot item);
}
