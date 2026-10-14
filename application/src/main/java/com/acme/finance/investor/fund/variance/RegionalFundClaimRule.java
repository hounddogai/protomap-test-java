package com.acme.finance.investor.fund.variance;

import java.util.List;

/** A rule a regional fund claim must pass. Check returns its problems, or none. */
public interface RegionalFundClaimRule {
    List<String> check(RegionalFundClaim item);
}
