package com.acme.finance.credit.creditline.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps strict credit line scores by code. */
public interface StrictCreditLineScoreStore {
    Optional<StrictCreditLineScore> find(String code);

    void save(StrictCreditLineScore item);

    boolean remove(String code);

    List<StrictCreditLineScore> list();
}
