package com.acme.finance.leasing.amortization.notice;

import java.util.List;

/** A rule a lenient amortization ledger must pass. Check returns its problems, or none. */
public interface LenientAmortizationLedgerRule {
    List<String> check(LenientAmortizationLedger item);
}
