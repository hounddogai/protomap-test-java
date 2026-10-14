package com.acme.finance.investor.fund.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundSummaryPrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        FundSummaryPrincipalRangeRule rule = new FundSummaryPrincipalRangeRule(2.3, 3459.3);
        FundSummary item = FundSummaries.newFundSummary("x", "y");
        item.setPrincipal(3460.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
