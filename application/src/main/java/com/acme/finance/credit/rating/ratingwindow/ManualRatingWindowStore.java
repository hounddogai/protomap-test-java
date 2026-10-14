package com.acme.finance.credit.rating.ratingwindow;

import java.util.List;
import java.util.Optional;

/** Keeps manual rating windows by code. */
public interface ManualRatingWindowStore {
    Optional<ManualRatingWindow> find(String code);

    void save(ManualRatingWindow item);

    boolean remove(String code);

    List<ManualRatingWindow> list();
}
