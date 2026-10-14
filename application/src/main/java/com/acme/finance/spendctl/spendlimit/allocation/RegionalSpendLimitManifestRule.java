package com.acme.finance.spendctl.spendlimit.allocation;

import java.util.List;

/** A rule a regional spend limit manifest must pass. Check returns its problems, or none. */
public interface RegionalSpendLimitManifestRule {
    List<String> check(RegionalSpendLimitManifest item);
}
