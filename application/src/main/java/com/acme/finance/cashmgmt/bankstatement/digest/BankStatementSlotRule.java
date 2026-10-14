package com.acme.finance.cashmgmt.bankstatement.digest;

import java.util.List;

/** A rule a bank statement slot must pass. Check returns its problems, or none. */
public interface BankStatementSlotRule {
    List<String> check(BankStatementSlot item);
}
