package com.acme.finance.investor.allocation.allocationwindow;

import java.util.List;

/** A rule a global allocation window must pass. Check returns its problems, or none. */
public interface GlobalAllocationWindowRule {
    List<String> check(GlobalAllocationWindow item);
}
