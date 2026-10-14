package com.acme.finance.credit.exposure.manifest;

import java.util.List;

/** A rule a exposure allocation must pass. Check returns its problems, or none. */
public interface ExposureAllocationRule {
    List<String> check(ExposureAllocation item);
}
