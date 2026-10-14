package com.acme.finance.revrec.billing.window;

import java.util.List;

/** A rule a billing manifest must pass. Check returns its problems, or none. */
public interface BillingManifestRule {
    List<String> check(BillingManifest item);
}
