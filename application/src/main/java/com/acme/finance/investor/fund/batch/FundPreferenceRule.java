package com.acme.finance.investor.fund.batch;

import java.util.List;

/** A rule a fund preference must pass. Check returns its problems, or none. */
public interface FundPreferenceRule {
    List<String> check(FundPreference item);
}
