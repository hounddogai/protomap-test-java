package com.acme.finance.leasing.renewal.renewalproposal;

import java.util.List;

/** A rule a scheduled renewal rollup must pass. Check returns its problems, or none. */
public interface ScheduledRenewalRollupRule {
    List<String> check(ScheduledRenewalRollup item);
}
