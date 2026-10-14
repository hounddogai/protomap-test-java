package com.acme.finance.spendctl.receipt.draft;

import java.util.ArrayList;

public final class ReceiptDrafts {
    private ReceiptDrafts() {}

    /** Starts a receipt draft in status draft. */
    public static ReceiptDraft newReceiptDraft(String code, String name) {
        return new ReceiptDraft(code, name, "", 0.0, "", "", 0.0, "", 0, new ArrayList<>(), ReceiptDraftStatus.DRAFT);
    }
}
