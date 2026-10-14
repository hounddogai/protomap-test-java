package com.acme.finance.revrec.billing.slot;

import java.util.List;

/** A rule a billing notice must pass. Check returns its problems, or none. */
public interface BillingNoticeRule {
    List<String> check(BillingNotice item);
}
