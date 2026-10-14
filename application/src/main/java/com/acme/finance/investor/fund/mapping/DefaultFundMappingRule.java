package com.acme.finance.investor.fund.mapping;

import java.util.List;

/** A rule a default fund mapping must pass. Check returns its problems, or none. */
public interface DefaultFundMappingRule {
    List<String> check(DefaultFundMapping item);
}
