package com.acme.finance.credit.creditline.budget;

import java.util.List;
import java.util.Optional;

/** Keeps primary credit line windows by code. */
public interface PrimaryCreditLineWindowStore {
    Optional<PrimaryCreditLineWindow> find(String code);

    void save(PrimaryCreditLineWindow item);

    boolean remove(String code);

    List<PrimaryCreditLineWindow> list();
}
