package com.acme.finance.investor.nav.slot;

import java.util.List;

/** A rule a scheduled nav slot must pass. Check returns its problems, or none. */
public interface ScheduledNavSlotRule {
    List<String> check(ScheduledNavSlot item);
}
