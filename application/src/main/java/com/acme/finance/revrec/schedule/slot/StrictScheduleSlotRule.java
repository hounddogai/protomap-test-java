package com.acme.finance.revrec.schedule.slot;

import java.util.List;

/** A rule a strict schedule slot must pass. Check returns its problems, or none. */
public interface StrictScheduleSlotRule {
    List<String> check(StrictScheduleSlot item);
}
