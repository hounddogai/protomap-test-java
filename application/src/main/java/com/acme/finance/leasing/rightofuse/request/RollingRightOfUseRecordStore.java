package com.acme.finance.leasing.rightofuse.request;

import java.util.List;
import java.util.Optional;

/** Keeps rolling right of use records by code. */
public interface RollingRightOfUseRecordStore {
    Optional<RollingRightOfUseRecord> find(String code);

    void save(RollingRightOfUseRecord item);

    boolean remove(String code);

    List<RollingRightOfUseRecord> list();
}
