package com.acme.finance.revrec.billing.budget;

import java.util.List;

/** A rule a manual billing notice must pass. Check returns its problems, or none. */
public interface ManualBillingNoticeRule {
    List<String> check(ManualBillingNotice item);
}
