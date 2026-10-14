package com.acme.finance.investor.nav.navcheckpoint;

import java.util.List;

/** A rule a batched nav group must pass. Check returns its problems, or none. */
public interface BatchedNavGroupRule {
    List<String> check(BatchedNavGroup item);
}
