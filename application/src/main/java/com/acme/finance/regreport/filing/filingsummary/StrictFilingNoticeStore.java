package com.acme.finance.regreport.filing.filingsummary;

import java.util.List;
import java.util.Optional;

/** Keeps strict filing notices by code. */
public interface StrictFilingNoticeStore {
    Optional<StrictFilingNotice> find(String code);

    void save(StrictFilingNotice item);

    boolean remove(String code);

    List<StrictFilingNotice> list();
}
