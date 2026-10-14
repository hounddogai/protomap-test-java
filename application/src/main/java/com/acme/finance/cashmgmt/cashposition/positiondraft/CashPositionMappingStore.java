package com.acme.finance.cashmgmt.cashposition.positiondraft;

import java.util.List;
import java.util.Optional;

/** Keeps cash position mappings by code. */
public interface CashPositionMappingStore {
    Optional<CashPositionMapping> find(String code);

    void save(CashPositionMapping item);

    boolean remove(String code);

    List<CashPositionMapping> list();
}
