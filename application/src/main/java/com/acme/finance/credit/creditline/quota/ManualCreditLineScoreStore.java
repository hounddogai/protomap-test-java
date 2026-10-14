package com.acme.finance.credit.creditline.quota;

import java.util.List;
import java.util.Optional;

/** Keeps manual credit line scores by code. */
public interface ManualCreditLineScoreStore {
    Optional<ManualCreditLineScore> find(String code);

    void save(ManualCreditLineScore item);

    boolean remove(String code);

    List<ManualCreditLineScore> list();
}
