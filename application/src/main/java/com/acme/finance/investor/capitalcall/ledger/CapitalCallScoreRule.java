package com.acme.finance.investor.capitalcall.ledger;

import java.util.List;

/** A rule a capital call score must pass. Check returns its problems, or none. */
public interface CapitalCallScoreRule {
    List<String> check(CapitalCallScore item);
}
