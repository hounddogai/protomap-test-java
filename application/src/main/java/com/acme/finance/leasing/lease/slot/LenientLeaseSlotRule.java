package com.acme.finance.leasing.lease.slot;

import java.util.List;

/** A rule a lenient lease slot must pass. Check returns its problems, or none. */
public interface LenientLeaseSlotRule {
    List<String> check(LenientLeaseSlot item);
}
