package com.acme.finance.regreport.filing.template;

import java.util.List;

/** A rule a weighted filing snapshot must pass. Check returns its problems, or none. */
public interface WeightedFilingSnapshotRule {
    List<String> check(WeightedFilingSnapshot item);
}
