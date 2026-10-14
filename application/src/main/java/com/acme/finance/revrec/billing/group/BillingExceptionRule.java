package com.acme.finance.revrec.billing.group;

import java.util.List;

/** A rule a billing exception must pass. Check returns its problems, or none. */
public interface BillingExceptionRule {
    List<String> check(BillingException item);
}
