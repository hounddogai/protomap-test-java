package com.acme.finance.cashmgmt.bankstatement.manifest;

import java.util.List;

/** A rule a manual bank statement rollup must pass. Check returns its problems, or none. */
public interface ManualBankStatementRollupRule {
    List<String> check(ManualBankStatementRollup item);
}
