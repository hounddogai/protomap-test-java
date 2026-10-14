package com.acme.finance.investor.nav.navdigest;

import java.util.List;

/** A rule a pending nav exception must pass. Check returns its problems, or none. */
public interface PendingNavExceptionRule {
    List<String> check(PendingNavException item);
}
