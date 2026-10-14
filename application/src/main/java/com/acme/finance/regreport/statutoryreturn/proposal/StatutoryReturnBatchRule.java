package com.acme.finance.regreport.statutoryreturn.proposal;

import java.util.List;

/** A rule a statutory return batch must pass. Check returns its problems, or none. */
public interface StatutoryReturnBatchRule {
    List<String> check(StatutoryReturnBatch item);
}
