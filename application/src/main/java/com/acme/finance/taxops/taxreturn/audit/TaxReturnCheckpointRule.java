package com.acme.finance.taxops.taxreturn.audit;

import java.util.List;

/** A rule a tax return checkpoint must pass. Check returns its problems, or none. */
public interface TaxReturnCheckpointRule {
    List<String> check(TaxReturnCheckpoint item);
}
