package com.acme.finance.investor.allocation.profile;

import java.util.List;

/** A rule a legacy allocation mapping must pass. Check returns its problems, or none. */
public interface LegacyAllocationMappingRule {
    List<String> check(LegacyAllocationMapping item);
}
