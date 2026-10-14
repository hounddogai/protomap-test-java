package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import java.util.List;

/** A rule a legacy bank statement policy must pass. Check returns its problems, or none. */
public interface LegacyBankStatementPolicyRule {
    List<String> check(LegacyBankStatementPolicy item);
}
