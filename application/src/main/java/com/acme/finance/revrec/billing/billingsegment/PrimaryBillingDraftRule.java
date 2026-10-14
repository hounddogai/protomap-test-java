package com.acme.finance.revrec.billing.billingsegment;

import java.util.List;

/** A rule a primary billing draft must pass. Check returns its problems, or none. */
public interface PrimaryBillingDraftRule {
    List<String> check(PrimaryBillingDraft item);
}
