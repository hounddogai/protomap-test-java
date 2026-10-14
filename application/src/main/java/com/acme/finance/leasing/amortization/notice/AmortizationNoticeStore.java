package com.acme.finance.leasing.amortization.notice;

import java.util.List;
import java.util.Optional;

/** Keeps amortization notices by code. */
public interface AmortizationNoticeStore {
    Optional<AmortizationNotice> find(String code);

    void save(AmortizationNotice item);

    boolean remove(String code);

    List<AmortizationNotice> list();
}
