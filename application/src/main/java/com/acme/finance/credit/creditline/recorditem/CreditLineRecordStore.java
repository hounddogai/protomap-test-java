package com.acme.finance.credit.creditline.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps credit line records by code. */
public interface CreditLineRecordStore {
    Optional<CreditLineRecord> find(String code);

    void save(CreditLineRecord item);

    boolean remove(String code);

    List<CreditLineRecord> list();
}
