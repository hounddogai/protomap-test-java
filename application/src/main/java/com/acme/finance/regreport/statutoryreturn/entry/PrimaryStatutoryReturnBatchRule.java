package com.acme.finance.regreport.statutoryreturn.entry;

import java.util.List;

/** A rule a primary statutory return batch must pass. Check returns its problems, or none. */
public interface PrimaryStatutoryReturnBatchRule {
    List<String> check(PrimaryStatutoryReturnBatch item);
}
