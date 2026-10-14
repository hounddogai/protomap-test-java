package com.acme.finance.spendctl.spendlimit.agreement;

import java.util.List;

/** A rule a spend limit manifest must pass. Check returns its problems, or none. */
public interface SpendLimitManifestRule {
    List<String> check(SpendLimitManifest item);
}
