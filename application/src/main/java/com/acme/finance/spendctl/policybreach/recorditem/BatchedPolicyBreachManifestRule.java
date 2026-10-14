package com.acme.finance.spendctl.policybreach.recorditem;

import java.util.List;

/** A rule a batched policy breach manifest must pass. Check returns its problems, or none. */
public interface BatchedPolicyBreachManifestRule {
    List<String> check(BatchedPolicyBreachManifest item);
}
