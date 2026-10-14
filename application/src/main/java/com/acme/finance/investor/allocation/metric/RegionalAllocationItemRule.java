package com.acme.finance.investor.allocation.metric;

import java.util.List;

/** A rule a regional allocation item must pass. Check returns its problems, or none. */
public interface RegionalAllocationItemRule {
    List<String> check(RegionalAllocationItem item);
}
