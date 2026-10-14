package com.acme.finance.fpna.variance.preference;

import java.util.List;

/** A rule a regional variance slot must pass. Check returns its problems, or none. */
public interface RegionalVarianceSlotRule {
    List<String> check(RegionalVarianceSlot item);
}
