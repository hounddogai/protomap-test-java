package com.acme.finance.leasing.amortization.cycle;

import java.util.List;

/** A rule a weighted amortization snapshot must pass. Check returns its problems, or none. */
public interface WeightedAmortizationSnapshotRule {
    List<String> check(WeightedAmortizationSnapshot item);
}
