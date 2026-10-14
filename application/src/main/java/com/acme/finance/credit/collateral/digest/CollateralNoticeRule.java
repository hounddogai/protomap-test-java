package com.acme.finance.credit.collateral.digest;

import java.util.List;

/** A rule a collateral notice must pass. Check returns its problems, or none. */
public interface CollateralNoticeRule {
    List<String> check(CollateralNotice item);
}
