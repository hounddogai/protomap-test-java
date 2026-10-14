package com.acme.finance.leasing.amortization.rule;

import java.util.List;

/** A rule a tiered amortization snapshot must pass. Check returns its problems, or none. */
public interface TieredAmortizationSnapshotRule {
    List<String> check(TieredAmortizationSnapshot item);
}
