package com.acme.finance.spendctl.spendlimit.claim;

import java.util.List;

/** A rule a spend limit claim must pass. Check returns its problems, or none. */
public interface SpendLimitClaimRule {
    List<String> check(SpendLimitClaim item);
}
