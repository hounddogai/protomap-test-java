package com.acme.finance.regreport.statutoryreturn.returngroup;

import java.util.List;

/** A rule a tiered statutory return snapshot must pass. Check returns its problems, or none. */
public interface TieredStatutoryReturnSnapshotRule {
    List<String> check(TieredStatutoryReturnSnapshot item);
}
