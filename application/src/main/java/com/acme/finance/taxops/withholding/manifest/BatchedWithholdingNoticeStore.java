package com.acme.finance.taxops.withholding.manifest;

import java.util.List;
import java.util.Optional;

/** Keeps batched withholding notices by code. */
public interface BatchedWithholdingNoticeStore {
    Optional<BatchedWithholdingNotice> find(String code);

    void save(BatchedWithholdingNotice item);

    boolean remove(String code);

    List<BatchedWithholdingNotice> list();
}
