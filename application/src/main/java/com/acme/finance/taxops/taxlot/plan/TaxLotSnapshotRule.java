package com.acme.finance.taxops.taxlot.plan;

import java.util.List;

/** A rule a tax lot snapshot must pass. Check returns its problems, or none. */
public interface TaxLotSnapshotRule {
    List<String> check(TaxLotSnapshot item);
}
