package com.acme.finance.credit.exposure.manifest;

import java.util.List;

/** A rule a tiered exposure allocation must pass. Check returns its problems, or none. */
public interface TieredExposureAllocationRule {
    List<String> check(TieredExposureAllocation item);
}
