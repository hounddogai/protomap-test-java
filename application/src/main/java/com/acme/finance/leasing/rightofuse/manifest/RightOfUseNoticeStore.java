package com.acme.finance.leasing.rightofuse.manifest;

import java.util.List;
import java.util.Optional;

/** Keeps right of use notices by code. */
public interface RightOfUseNoticeStore {
    Optional<RightOfUseNotice> find(String code);

    void save(RightOfUseNotice item);

    boolean remove(String code);

    List<RightOfUseNotice> list();
}
