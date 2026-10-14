package com.acme.finance.taxops.withholding.withholdingrule;

import java.util.List;

/** A rule a withholding snapshot must pass. Check returns its problems, or none. */
public interface WithholdingSnapshotRule {
    List<String> check(WithholdingSnapshot item);
}
