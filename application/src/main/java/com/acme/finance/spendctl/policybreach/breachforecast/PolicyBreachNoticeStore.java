package com.acme.finance.spendctl.policybreach.breachforecast;

import java.util.List;
import java.util.Optional;

/** Keeps policy breach notices by code. */
public interface PolicyBreachNoticeStore {
    Optional<PolicyBreachNotice> find(String code);

    void save(PolicyBreachNotice item);

    boolean remove(String code);

    List<PolicyBreachNotice> list();
}
