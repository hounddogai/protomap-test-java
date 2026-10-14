package com.acme.finance.credit.exposure.segment;

import java.util.List;

/** A rule a exposure slot must pass. Check returns its problems, or none. */
public interface ExposureSlotRule {
    List<String> check(ExposureSlot item);
}
