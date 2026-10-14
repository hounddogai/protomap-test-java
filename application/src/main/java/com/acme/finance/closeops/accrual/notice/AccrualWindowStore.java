package com.acme.finance.closeops.accrual.notice;

import java.util.List;
import java.util.Optional;

/** Keeps accrual windows by code. */
public interface AccrualWindowStore {
    Optional<AccrualWindow> find(String code);

    void save(AccrualWindow item);

    boolean remove(String code);

    List<AccrualWindow> list();
}
