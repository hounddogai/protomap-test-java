package com.acme.finance.credit.collateral.agreement;

import java.util.List;

/** A rule a regional collateral agreement must pass. Check returns its problems, or none. */
public interface RegionalCollateralAgreementRule {
    List<String> check(RegionalCollateralAgreement item);
}
