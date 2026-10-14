package com.acme.finance.spendctl.spendlimit.bundle;

import java.util.List;

/** A rule a spend limit snapshot must pass. Check returns its problems, or none. */
public interface SpendLimitSnapshotRule {
    List<String> check(SpendLimitSnapshot item);
}
