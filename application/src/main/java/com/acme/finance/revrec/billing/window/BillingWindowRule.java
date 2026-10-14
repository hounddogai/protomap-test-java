package com.acme.finance.revrec.billing.window;

import java.util.List;

/** A rule a billing window must pass. Check returns its problems, or none. */
public interface BillingWindowRule {
    List<String> check(BillingWindow item);
}
