package com.acme.finance.taxops.withholding.review;

import java.util.List;
import java.util.Optional;

/** Keeps withholding windows by code. */
public interface WithholdingWindowStore {
    Optional<WithholdingWindow> find(String code);

    void save(WithholdingWindow item);

    boolean remove(String code);

    List<WithholdingWindow> list();
}
