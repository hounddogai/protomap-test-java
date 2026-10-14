package com.acme.finance.spendctl.receipt.quota;

import java.util.List;

/** A rule a receipt quota must pass. Check returns its problems, or none. */
public interface ReceiptQuotaRule {
    List<String> check(ReceiptQuota item);
}
