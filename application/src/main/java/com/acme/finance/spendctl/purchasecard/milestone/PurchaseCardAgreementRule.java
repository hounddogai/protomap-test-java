package com.acme.finance.spendctl.purchasecard.milestone;

import java.util.List;

/** A rule a purchase card agreement must pass. Check returns its problems, or none. */
public interface PurchaseCardAgreementRule {
    List<String> check(PurchaseCardAgreement item);
}
