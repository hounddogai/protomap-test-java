package com.acme.finance.revrec.billing.billingdigest;

import java.util.List;

/** A rule a billing audit must pass. Check returns its problems, or none. */
public interface BillingAuditRule {
    List<String> check(BillingAudit item);
}
