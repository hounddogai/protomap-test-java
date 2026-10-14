package com.acme.finance.investor.fund.preference;

import java.util.List;

/** A rule a fallback fund preference must pass. Check returns its problems, or none. */
public interface FallbackFundPreferenceRule {
    List<String> check(FallbackFundPreference item);
}
