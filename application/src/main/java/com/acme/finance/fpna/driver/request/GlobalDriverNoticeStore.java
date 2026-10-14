package com.acme.finance.fpna.driver.request;

import java.util.List;
import java.util.Optional;

/** Keeps global driver notices by code. */
public interface GlobalDriverNoticeStore {
    Optional<GlobalDriverNotice> find(String code);

    void save(GlobalDriverNotice item);

    boolean remove(String code);

    List<GlobalDriverNotice> list();
}
