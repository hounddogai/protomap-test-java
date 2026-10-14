package com.acme.finance.credit.collateral.snapshot;

import java.util.List;

/** A rule a collateral agreement must pass. Check returns its problems, or none. */
public interface CollateralAgreementRule {
    List<String> check(CollateralAgreement item);
}
