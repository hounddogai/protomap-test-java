package com.acme.finance.credit.collateral.recorditem;

import java.util.List;

/** A rule a collateral record must pass. Check returns its problems, or none. */
public interface CollateralRecordRule {
    List<String> check(CollateralRecord item);
}
