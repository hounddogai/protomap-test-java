package com.acme.finance.credit.creditline.quota;

import java.util.List;

/** A rule a pending credit line quota must pass. Check returns its problems, or none. */
public interface PendingCreditLineQuotaRule {
    List<String> check(PendingCreditLineQuota item);
}
