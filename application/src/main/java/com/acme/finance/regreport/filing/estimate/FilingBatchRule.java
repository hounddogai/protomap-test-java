package com.acme.finance.regreport.filing.estimate;

import java.util.List;

/** A rule a filing batch must pass. Check returns its problems, or none. */
public interface FilingBatchRule {
    List<String> check(FilingBatch item);
}
