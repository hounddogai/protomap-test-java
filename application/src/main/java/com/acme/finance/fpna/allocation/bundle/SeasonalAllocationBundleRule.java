package com.acme.finance.fpna.allocation.bundle;

import java.util.List;

/** A rule a seasonal allocation bundle must pass. Check returns its problems, or none. */
public interface SeasonalAllocationBundleRule {
    List<String> check(SeasonalAllocationBundle item);
}
