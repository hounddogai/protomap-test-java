package com.acme.finance.revrec.schedule.variance;

import java.util.List;

/** A rule a schedule slot must pass. Check returns its problems, or none. */
public interface ScheduleSlotRule {
    List<String> check(ScheduleSlot item);
}
