package com.acme.finance.fpna.allocation.allocationslot;

import java.util.List;

/** A rule a primary allocation slot must pass. Check returns its problems, or none. */
public interface PrimaryAllocationSlotRule {
    List<String> check(PrimaryAllocationSlot item);
}
