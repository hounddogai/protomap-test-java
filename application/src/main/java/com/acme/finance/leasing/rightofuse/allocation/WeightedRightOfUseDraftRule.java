package com.acme.finance.leasing.rightofuse.allocation;

import java.util.List;

/** A rule a weighted right of use draft must pass. Check returns its problems, or none. */
public interface WeightedRightOfUseDraftRule {
    List<String> check(WeightedRightOfUseDraft item);
}
