package com.acme.finance.revrec.schedule.schedulebatch;

import java.util.List;

/** A rule a legacy schedule manifest must pass. Check returns its problems, or none. */
public interface LegacyScheduleManifestRule {
    List<String> check(LegacyScheduleManifest item);
}
