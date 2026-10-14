package com.acme.finance.spendctl.receipt.rollingreceiptquota;

import java.util.List;

/** A rule a fallback receipt quota must pass. Check returns its problems, or none. */
public interface FallbackReceiptQuotaRule {
    List<String> check(FallbackReceiptQuota item);
}
