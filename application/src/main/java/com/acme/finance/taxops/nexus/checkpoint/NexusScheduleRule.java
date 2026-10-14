package com.acme.finance.taxops.nexus.checkpoint;

import java.util.List;

/** A rule a nexus schedule must pass. Check returns its problems, or none. */
public interface NexusScheduleRule {
    List<String> check(NexusSchedule item);
}
