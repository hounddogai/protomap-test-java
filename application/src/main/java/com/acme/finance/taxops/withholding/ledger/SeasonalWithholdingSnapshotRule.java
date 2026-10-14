package com.acme.finance.taxops.withholding.ledger;

import java.util.List;

/** A rule a seasonal withholding snapshot must pass. Check returns its problems, or none. */
public interface SeasonalWithholdingSnapshotRule {
    List<String> check(SeasonalWithholdingSnapshot item);
}
