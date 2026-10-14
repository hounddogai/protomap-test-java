package com.acme.finance.credit.limitbreach.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps limit breach notices by code. */
public interface LimitBreachNoticeStore {
    Optional<LimitBreachNotice> find(String code);

    void save(LimitBreachNotice item);

    boolean remove(String code);

    List<LimitBreachNotice> list();
}
