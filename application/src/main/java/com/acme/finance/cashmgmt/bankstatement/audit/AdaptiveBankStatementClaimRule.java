package com.acme.finance.cashmgmt.bankstatement.audit;

import java.util.List;

/** A rule a adaptive bank statement claim must pass. Check returns its problems, or none. */
public interface AdaptiveBankStatementClaimRule {
    List<String> check(AdaptiveBankStatementClaim item);
}
