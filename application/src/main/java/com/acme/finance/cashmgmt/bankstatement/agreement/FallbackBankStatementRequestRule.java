package com.acme.finance.cashmgmt.bankstatement.agreement;

import java.util.List;

/** A rule a fallback bank statement request must pass. Check returns its problems, or none. */
public interface FallbackBankStatementRequestRule {
    List<String> check(FallbackBankStatementRequest item);
}
