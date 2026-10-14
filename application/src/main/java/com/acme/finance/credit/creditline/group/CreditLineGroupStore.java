package com.acme.finance.credit.creditline.group;

import java.util.List;
import java.util.Optional;

/** Keeps credit line groups by code. */
public interface CreditLineGroupStore {
    Optional<CreditLineGroup> find(String code);

    void save(CreditLineGroup item);

    boolean remove(String code);

    List<CreditLineGroup> list();
}
