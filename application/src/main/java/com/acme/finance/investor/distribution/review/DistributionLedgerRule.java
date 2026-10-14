package com.acme.finance.investor.distribution.review;

import java.util.List;

/** A rule a distribution ledger must pass. Check returns its problems, or none. */
public interface DistributionLedgerRule {
    List<String> check(DistributionLedger item);
}
