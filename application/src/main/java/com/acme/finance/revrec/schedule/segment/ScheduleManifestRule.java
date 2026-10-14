package com.acme.finance.revrec.schedule.segment;

import java.util.List;

/** A rule a schedule manifest must pass. Check returns its problems, or none. */
public interface ScheduleManifestRule {
    List<String> check(ScheduleManifest item);
}
