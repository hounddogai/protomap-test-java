package com.acme.finance.investor.fund.preference;

import java.util.List;

/** A rule a manual fund mapping must pass. Check returns its problems, or none. */
public interface ManualFundMappingRule {
    List<String> check(ManualFundMapping item);
}
