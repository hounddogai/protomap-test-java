package com.acme.finance.fpna.variance.draft;

import java.util.List;
import java.util.Optional;

/** Keeps variance notices by code. */
public interface VarianceNoticeStore {
    Optional<VarianceNotice> find(String code);

    void save(VarianceNotice item);

    boolean remove(String code);

    List<VarianceNotice> list();
}
