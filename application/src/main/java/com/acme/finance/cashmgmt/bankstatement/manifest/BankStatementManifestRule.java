package com.acme.finance.cashmgmt.bankstatement.manifest;

import java.util.List;

/** A rule a bank statement manifest must pass. Check returns its problems, or none. */
public interface BankStatementManifestRule {
    List<String> check(BankStatementManifest item);
}
