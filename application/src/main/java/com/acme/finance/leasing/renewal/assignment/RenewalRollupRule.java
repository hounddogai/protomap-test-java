package com.acme.finance.leasing.renewal.assignment;

import java.util.List;

/** A rule a renewal rollup must pass. Check returns its problems, or none. */
public interface RenewalRollupRule {
    List<String> check(RenewalRollup item);
}
