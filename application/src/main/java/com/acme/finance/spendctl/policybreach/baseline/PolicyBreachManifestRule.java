package com.acme.finance.spendctl.policybreach.baseline;

import java.util.List;

/** A rule a policy breach manifest must pass. Check returns its problems, or none. */
public interface PolicyBreachManifestRule {
    List<String> check(PolicyBreachManifest item);
}
