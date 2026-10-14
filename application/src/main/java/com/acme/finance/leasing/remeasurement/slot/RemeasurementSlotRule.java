package com.acme.finance.leasing.remeasurement.slot;

import java.util.List;

/** A rule a remeasurement slot must pass. Check returns its problems, or none. */
public interface RemeasurementSlotRule {
    List<String> check(RemeasurementSlot item);
}
