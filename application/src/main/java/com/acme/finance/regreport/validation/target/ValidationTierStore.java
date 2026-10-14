package com.acme.finance.regreport.validation.target;

import java.util.List;
import java.util.Optional;

/** Keeps validation tiers by code. */
public interface ValidationTierStore {
    Optional<ValidationTier> find(String code);

    void save(ValidationTier item);

    boolean remove(String code);

    List<ValidationTier> list();
}
