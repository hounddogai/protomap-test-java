package com.acme.finance.leasing.rightofuse.draft;

import java.util.List;
import java.util.Optional;

/** Keeps right of use records by code. */
public interface RightOfUseRecordStore {
    Optional<RightOfUseRecord> find(String code);

    void save(RightOfUseRecord item);

    boolean remove(String code);

    List<RightOfUseRecord> list();
}
