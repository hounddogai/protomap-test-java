package com.acme.finance.leasing.rightofuse.exception;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled right of use requests by code. */
public interface ScheduledRightOfUseRequestStore {
    Optional<ScheduledRightOfUseRequest> find(String code);

    void save(ScheduledRightOfUseRequest item);

    boolean remove(String code);

    List<ScheduledRightOfUseRequest> list();
}
