package com.acme.finance.taxops.taxlot.batch;

import java.util.List;

/** A rule a tax lot batch must pass. Check returns its problems, or none. */
public interface TaxLotBatchRule {
    List<String> check(TaxLotBatch item);
}
