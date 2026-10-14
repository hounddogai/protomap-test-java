package com.acme.finance.leasing.renewal.renewalschedule;

import java.util.List;

/** A rule a renewal quota must pass. Check returns its problems, or none. */
public interface RenewalQuotaRule {
    List<String> check(RenewalQuota item);
}
