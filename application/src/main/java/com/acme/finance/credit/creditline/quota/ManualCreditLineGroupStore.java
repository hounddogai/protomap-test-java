package com.acme.finance.credit.creditline.quota;

import java.util.List;
import java.util.Optional;

/** Keeps manual credit line groups by code. */
public interface ManualCreditLineGroupStore {
    Optional<ManualCreditLineGroup> find(String code);

    void save(ManualCreditLineGroup item);

    boolean remove(String code);

    List<ManualCreditLineGroup> list();
}
