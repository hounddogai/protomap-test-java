package com.acme.finance.investor.fund.budget;

import java.util.List;

/** A rule a fund entry must pass. Check returns its problems, or none. */
public interface FundEntryRule {
    List<String> check(FundEntry item);
}
