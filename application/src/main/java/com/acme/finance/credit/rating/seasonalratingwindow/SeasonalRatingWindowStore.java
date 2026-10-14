package com.acme.finance.credit.rating.seasonalratingwindow;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal rating windows by code. */
public interface SeasonalRatingWindowStore {
    Optional<SeasonalRatingWindow> find(String code);

    void save(SeasonalRatingWindow item);

    boolean remove(String code);

    List<SeasonalRatingWindow> list();
}
