package com.acme.finance.investor.nav.batch;

import java.util.List;

/** A rule a nav batch must pass. Check returns its problems, or none. */
public interface NavBatchRule {
    List<String> check(NavBatch item);
}
