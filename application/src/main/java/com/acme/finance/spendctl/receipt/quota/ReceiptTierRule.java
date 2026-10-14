package com.acme.finance.spendctl.receipt.quota;

import java.util.List;

/** A rule a receipt tier must pass. Check returns its problems, or none. */
public interface ReceiptTierRule {
    List<String> check(ReceiptTier item);
}
