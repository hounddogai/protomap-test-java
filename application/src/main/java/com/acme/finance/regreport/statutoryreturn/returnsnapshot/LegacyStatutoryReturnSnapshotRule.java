package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

import java.util.List;

/** A rule a legacy statutory return snapshot must pass. Check returns its problems, or none. */
public interface LegacyStatutoryReturnSnapshotRule {
    List<String> check(LegacyStatutoryReturnSnapshot item);
}
