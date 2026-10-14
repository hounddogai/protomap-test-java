package com.acme.finance.regreport.filing.score;

import java.util.List;
import java.util.Optional;

/** Keeps filing notices by code. */
public interface FilingNoticeStore {
    Optional<FilingNotice> find(String code);

    void save(FilingNotice item);

    boolean remove(String code);

    List<FilingNotice> list();
}
