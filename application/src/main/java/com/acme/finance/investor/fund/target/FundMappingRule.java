package com.acme.finance.investor.fund.target;

import java.util.List;

/** A rule a fund mapping must pass. Check returns its problems, or none. */
public interface FundMappingRule {
    List<String> check(FundMapping item);
}
