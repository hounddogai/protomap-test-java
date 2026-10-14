package com.acme.finance.leasing.lease.preference;

import java.util.List;

/** A rule a lease slot must pass. Check returns its problems, or none. */
public interface LeaseSlotRule {
    List<String> check(LeaseSlot item);
}
