package com.acme.finance.leasing.amortization.snapshot;

import java.util.List;

/** A rule a amortization snapshot must pass. Check returns its problems, or none. */
public interface AmortizationSnapshotRule {
    List<String> check(AmortizationSnapshot item);
}
