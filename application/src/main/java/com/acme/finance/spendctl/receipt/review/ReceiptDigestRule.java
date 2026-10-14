package com.acme.finance.spendctl.receipt.review;

import java.util.List;

/** A rule a receipt digest must pass. Check returns its problems, or none. */
public interface ReceiptDigestRule {
    List<String> check(ReceiptDigest item);
}
