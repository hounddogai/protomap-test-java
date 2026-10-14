package com.acme.finance.spendctl.receipt.notice;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive receipt notices by code. */
public interface AdaptiveReceiptNoticeStore {
    Optional<AdaptiveReceiptNotice> find(String code);

    void save(AdaptiveReceiptNotice item);

    boolean remove(String code);

    List<AdaptiveReceiptNotice> list();
}
