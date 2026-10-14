package com.acme.finance.taxops.nexus.schedule;

import java.util.List;

/** A rule a fallback nexus schedule must pass. Check returns its problems, or none. */
public interface FallbackNexusScheduleRule {
    List<String> check(FallbackNexusSchedule item);
}
