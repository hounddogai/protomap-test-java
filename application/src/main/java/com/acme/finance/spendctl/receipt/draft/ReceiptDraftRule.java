package com.acme.finance.spendctl.receipt.draft;

import java.util.List;

/** A rule a receipt draft must pass. Check returns its problems, or none. */
public interface ReceiptDraftRule {
    List<String> check(ReceiptDraft item);
}
