package com.acme.finance.taxops.withholding.proposal;

import java.util.List;

/** A rule a withholding batch must pass. Check returns its problems, or none. */
public interface WithholdingBatchRule {
    List<String> check(WithholdingBatch item);
}
