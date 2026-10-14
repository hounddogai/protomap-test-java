package com.acme.finance.leasing.renewal.entry;

import java.util.List;

/** A rule a weighted renewal entry must pass. Check returns its problems, or none. */
public interface WeightedRenewalEntryRule {
    List<String> check(WeightedRenewalEntry item);
}
