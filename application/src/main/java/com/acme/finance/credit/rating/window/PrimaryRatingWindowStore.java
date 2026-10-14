package com.acme.finance.credit.rating.window;

import java.util.List;
import java.util.Optional;

/** Keeps primary rating windows by code. */
public interface PrimaryRatingWindowStore {
    Optional<PrimaryRatingWindow> find(String code);

    void save(PrimaryRatingWindow item);

    boolean remove(String code);

    List<PrimaryRatingWindow> list();
}
