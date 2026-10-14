package com.acme.finance.credit.creditline.group;

import java.util.List;
import java.util.Optional;

/** Keeps credit line windows by code. */
public interface CreditLineWindowStore {
    Optional<CreditLineWindow> find(String code);

    void save(CreditLineWindow item);

    boolean remove(String code);

    List<CreditLineWindow> list();
}
