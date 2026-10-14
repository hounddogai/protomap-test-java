package com.acme.finance.investor.allocation.item;

import java.util.List;

/** A rule a legacy allocation baseline must pass. Check returns its problems, or none. */
public interface LegacyAllocationBaselineRule {
    List<String> check(LegacyAllocationBaseline item);
}
