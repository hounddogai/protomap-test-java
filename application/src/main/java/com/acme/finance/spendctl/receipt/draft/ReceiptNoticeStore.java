package com.acme.finance.spendctl.receipt.draft;

import java.util.List;
import java.util.Optional;

/** Keeps receipt notices by code. */
public interface ReceiptNoticeStore {
    Optional<ReceiptNotice> find(String code);

    void save(ReceiptNotice item);

    boolean remove(String code);

    List<ReceiptNotice> list();
}
