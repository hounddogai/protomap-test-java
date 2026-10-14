package com.acme.finance.credit.collateral.target;

import java.util.List;

/** A rule a collateral batch must pass. Check returns its problems, or none. */
public interface CollateralBatchRule {
    List<String> check(CollateralBatch item);
}
