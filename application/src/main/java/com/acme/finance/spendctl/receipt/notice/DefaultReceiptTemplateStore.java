package com.acme.finance.spendctl.receipt.notice;

import java.util.List;
import java.util.Optional;

/** Keeps default receipt templates by code. */
public interface DefaultReceiptTemplateStore {
    Optional<DefaultReceiptTemplate> find(String code);

    void save(DefaultReceiptTemplate item);

    boolean remove(String code);

    List<DefaultReceiptTemplate> list();
}
