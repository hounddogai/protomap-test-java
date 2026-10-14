package com.acme.finance.fpna.variance.manifest;

import java.util.List;

/** A rule a variance slot must pass. Check returns its problems, or none. */
public interface VarianceSlotRule {
    List<String> check(VarianceSlot item);
}
