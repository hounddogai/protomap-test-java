package com.acme.finance.cashmgmt.bankstatement.batch;

import java.util.List;

/** A rule a lenient bank statement profile must pass. Check returns its problems, or none. */
public interface LenientBankStatementProfileRule {
    List<String> check(LenientBankStatementProfile item);
}
