package com.acme.finance.investor.capitalcall.claim;

import java.util.List;

/** A rule a capital call claim must pass. Check returns its problems, or none. */
public interface CapitalCallClaimRule {
    List<String> check(CapitalCallClaim item);
}
