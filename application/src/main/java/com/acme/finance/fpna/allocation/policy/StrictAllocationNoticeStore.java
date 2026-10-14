package com.acme.finance.fpna.allocation.policy;

import java.util.List;
import java.util.Optional;

/** Keeps strict allocation notices by code. */
public interface StrictAllocationNoticeStore {
    Optional<StrictAllocationNotice> find(String code);

    void save(StrictAllocationNotice item);

    boolean remove(String code);

    List<StrictAllocationNotice> list();
}
