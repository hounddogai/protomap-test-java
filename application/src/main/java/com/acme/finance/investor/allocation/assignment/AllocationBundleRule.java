package com.acme.finance.investor.allocation.assignment;

import java.util.List;

/** A rule a allocation bundle must pass. Check returns its problems, or none. */
public interface AllocationBundleRule {
    List<String> check(AllocationBundle item);
}
