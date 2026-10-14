package com.acme.finance.revrec.billing.segment;

import java.util.List;

/** A rule a billing draft must pass. Check returns its problems, or none. */
public interface BillingDraftRule {
    List<String> check(BillingDraft item);
}
