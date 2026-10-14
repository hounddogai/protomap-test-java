package com.acme.finance.revrec.billing.segment;

import java.util.List;

/** A rule a billing ledger must pass. Check returns its problems, or none. */
public interface BillingLedgerRule {
    List<String> check(BillingLedger item);
}
