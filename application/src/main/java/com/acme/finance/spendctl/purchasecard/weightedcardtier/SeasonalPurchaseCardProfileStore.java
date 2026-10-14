package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal purchase card profiles by code. */
public interface SeasonalPurchaseCardProfileStore {
    Optional<SeasonalPurchaseCardProfile> find(String code);

    void save(SeasonalPurchaseCardProfile item);

    boolean remove(String code);

    List<SeasonalPurchaseCardProfile> list();
}
