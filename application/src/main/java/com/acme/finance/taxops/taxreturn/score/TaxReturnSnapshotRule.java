package com.acme.finance.taxops.taxreturn.score;

import java.util.List;

/** A rule a tax return snapshot must pass. Check returns its problems, or none. */
public interface TaxReturnSnapshotRule {
    List<String> check(TaxReturnSnapshot item);
}
