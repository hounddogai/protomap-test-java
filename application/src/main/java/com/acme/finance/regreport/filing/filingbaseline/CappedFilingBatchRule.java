package com.acme.finance.regreport.filing.filingbaseline;

import java.util.List;

/** A rule a capped filing batch must pass. Check returns its problems, or none. */
public interface CappedFilingBatchRule {
    List<String> check(CappedFilingBatch item);
}
