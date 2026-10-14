package com.acme.finance.investor.fund.reservation;

import java.util.List;

/** A rule a fund rule must pass. Check returns its problems, or none. */
public interface FundRuleRule {
    List<String> check(FundRule item);
}
