package com.acme.finance.investor.capitalcall.milestone;

import java.util.List;

/** A rule a capital call batch must pass. Check returns its problems, or none. */
public interface CapitalCallBatchRule {
    List<String> check(CapitalCallBatch item);
}
