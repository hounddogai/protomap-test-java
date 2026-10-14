package com.acme.finance.investor.nav.overrideitem;

import java.util.List;

/** A rule a nav allocation must pass. Check returns its problems, or none. */
public interface NavAllocationRule {
    List<String> check(NavAllocation item);
}
