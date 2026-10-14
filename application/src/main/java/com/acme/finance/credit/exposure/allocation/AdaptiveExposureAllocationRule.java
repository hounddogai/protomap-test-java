package com.acme.finance.credit.exposure.allocation;

import java.util.List;

/** A rule a adaptive exposure allocation must pass. Check returns its problems, or none. */
public interface AdaptiveExposureAllocationRule {
    List<String> check(AdaptiveExposureAllocation item);
}
