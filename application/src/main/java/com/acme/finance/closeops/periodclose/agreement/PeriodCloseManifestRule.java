package com.acme.finance.closeops.periodclose.agreement;

import java.util.List;

/** A rule a period close manifest must pass. Check returns its problems, or none. */
public interface PeriodCloseManifestRule {
    List<String> check(PeriodCloseManifest item);
}
