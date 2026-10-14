package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import java.util.List;
import java.util.Optional;

/** Keeps cash position segments by code. */
public interface CashPositionSegmentStore {
    Optional<CashPositionSegment> find(String code);

    void save(CashPositionSegment item);

    boolean remove(String code);

    List<CashPositionSegment> list();
}
