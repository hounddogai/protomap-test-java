package com.acme.finance.revrec.billing.template;

import java.util.List;

/** A rule a billing agreement must pass. Check returns its problems, or none. */
public interface BillingAgreementRule {
    List<String> check(BillingAgreement item);
}
