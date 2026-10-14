package com.acme.finance.spendctl.receipt.receiptagreement;

import java.util.List;

/** A rule a manual receipt agreement must pass. Check returns its problems, or none. */
public interface ManualReceiptAgreementRule {
    List<String> check(ManualReceiptAgreement item);
}
