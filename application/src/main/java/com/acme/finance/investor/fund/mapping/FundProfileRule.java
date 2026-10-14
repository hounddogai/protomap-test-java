package com.acme.finance.investor.fund.mapping;

import java.util.List;

/** A rule a fund profile must pass. Check returns its problems, or none. */
public interface FundProfileRule {
    List<String> check(FundProfile item);
}
