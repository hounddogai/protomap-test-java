package com.acme.finance.credit.covenant.notice;

import java.util.List;

/** A rule a tiered covenant claim must pass. Check returns its problems, or none. */
public interface TieredCovenantClaimRule {
    List<String> check(TieredCovenantClaim item);
}
