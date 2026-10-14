package com.acme.finance.spendctl.receipt.draft;

import java.util.List;

/** A rule a receipt notice must pass. Check returns its problems, or none. */
public interface ReceiptNoticeRule {
    List<String> check(ReceiptNotice item);
}
