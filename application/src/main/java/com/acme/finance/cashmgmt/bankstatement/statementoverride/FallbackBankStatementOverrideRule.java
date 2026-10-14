package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import java.util.List;

/** A rule a fallback bank statement override must pass. Check returns its problems, or none. */
public interface FallbackBankStatementOverrideRule {
    List<String> check(FallbackBankStatementOverride item);
}
