package com.acme.finance.taxops.nexus.score;

import java.util.List;

/** A rule a manual nexus schedule must pass. Check returns its problems, or none. */
public interface ManualNexusScheduleRule {
    List<String> check(ManualNexusSchedule item);
}
