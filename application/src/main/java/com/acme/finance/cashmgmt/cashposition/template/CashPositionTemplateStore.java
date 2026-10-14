package com.acme.finance.cashmgmt.cashposition.template;

import java.util.List;
import java.util.Optional;

/** Keeps cash position templates by code. */
public interface CashPositionTemplateStore {
    Optional<CashPositionTemplate> find(String code);

    void save(CashPositionTemplate item);

    boolean remove(String code);

    List<CashPositionTemplate> list();
}
