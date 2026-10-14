package com.acme.finance.spendctl.policybreach.mapping;

import java.util.List;

/** A rule a primary policy breach ledger must pass. Check returns its problems, or none. */
public interface PrimaryPolicyBreachLedgerRule {
    List<String> check(PrimaryPolicyBreachLedger item);
}
