package com.acme.finance.credit.creditline.group;

import java.util.List;

/** A rule a credit line quota must pass. Check returns its problems, or none. */
public interface CreditLineQuotaRule {
    List<String> check(CreditLineQuota item);
}
