package com.acme.finance.investor.fund.claim;

import java.util.List;

/** A rule a fund claim must pass. Check returns its problems, or none. */
public interface FundClaimRule {
    List<String> check(FundClaim item);
}
