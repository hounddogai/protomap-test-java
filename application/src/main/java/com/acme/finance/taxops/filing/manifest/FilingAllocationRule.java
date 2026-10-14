package com.acme.finance.taxops.filing.manifest;

import java.util.List;

/** A rule a filing allocation must pass. Check returns its problems, or none. */
public interface FilingAllocationRule {
    List<String> check(FilingAllocation item);
}
