package com.acme.finance.leasing.amortization.amortizationdraft;

import java.util.List;

/** A rule a amortization ledger must pass. Check returns its problems, or none. */
public interface AmortizationLedgerRule {
    List<String> check(AmortizationLedger item);
}
