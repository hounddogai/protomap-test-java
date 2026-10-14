package com.acme.finance.spendctl.receipt.receiptquota;

import java.util.List;

/** A rule a capped receipt quota must pass. Check returns its problems, or none. */
public interface CappedReceiptQuotaRule {
    List<String> check(CappedReceiptQuota item);
}
