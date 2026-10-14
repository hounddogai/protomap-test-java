package com.acme.finance.investor.allocation.proposal;

import java.util.List;

/** A rule a allocation preference must pass. Check returns its problems, or none. */
public interface AllocationPreferenceRule {
    List<String> check(AllocationPreference item);
}
