package com.acme.finance.spendctl.receipt.score;

import java.util.List;

/** A rule a receipt agreement must pass. Check returns its problems, or none. */
public interface ReceiptAgreementRule {
    List<String> check(ReceiptAgreement item);
}
