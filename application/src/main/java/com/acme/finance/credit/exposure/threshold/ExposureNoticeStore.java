package com.acme.finance.credit.exposure.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps exposure notices by code. */
public interface ExposureNoticeStore {
    Optional<ExposureNotice> find(String code);

    void save(ExposureNotice item);

    boolean remove(String code);

    List<ExposureNotice> list();
}
