package com.acme.finance.cashmgmt.bankstatement.audit;

import java.util.List;

/** A rule a manual bank statement group must pass. Check returns its problems, or none. */
public interface ManualBankStatementGroupRule {
    List<String> check(ManualBankStatementGroup item);
}
