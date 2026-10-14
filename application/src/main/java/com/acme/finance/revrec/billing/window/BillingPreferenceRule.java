package com.acme.finance.revrec.billing.window;

import java.util.List;

/** A rule a billing preference must pass. Check returns its problems, or none. */
public interface BillingPreferenceRule {
    List<String> check(BillingPreference item);
}
