package com.acme.finance.taxops.withholding.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps withholding notices by code. */
public interface WithholdingNoticeStore {
    Optional<WithholdingNotice> find(String code);

    void save(WithholdingNotice item);

    boolean remove(String code);

    List<WithholdingNotice> list();
}
