package com.acme.finance.leasing.renewal.proposal;

import java.util.List;

/** A rule a weighted renewal override must pass. Check returns its problems, or none. */
public interface WeightedRenewalOverrideRule {
    List<String> check(WeightedRenewalOverride item);
}
