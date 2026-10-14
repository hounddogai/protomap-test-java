package com.acme.finance.investor.allocation.metric;

import java.util.ArrayList;
import java.util.List;

public final class RegionalAllocationItemRules {
    private RegionalAllocationItemRules() {}

    public static RegionalAllocationItemValidator defaultRegionalAllocationItemValidator() {
        return new RegionalAllocationItemValidator(
                new ArrayList<>(List.of(
                        new RegionalAllocationItemReviewerLengthRule(3600),
                        new RegionalAllocationItemSourceLengthRule(120),
                        new RegionalAllocationItemRetriesRangeRule(32, 86400),
                        new RegionalAllocationItemNameLengthRule(32))));
    }
}
