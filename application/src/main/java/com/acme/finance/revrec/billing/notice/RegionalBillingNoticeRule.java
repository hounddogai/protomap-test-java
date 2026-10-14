package com.acme.finance.revrec.billing.notice;

import java.util.List;

/** A rule a regional billing notice must pass. Check returns its problems, or none. */
public interface RegionalBillingNoticeRule {
    List<String> check(RegionalBillingNotice item);
}
