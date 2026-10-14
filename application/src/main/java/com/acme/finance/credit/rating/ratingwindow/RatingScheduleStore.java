package com.acme.finance.credit.rating.ratingwindow;

import java.util.List;
import java.util.Optional;

/** Keeps rating schedules by code. */
public interface RatingScheduleStore {
    Optional<RatingSchedule> find(String code);

    void save(RatingSchedule item);

    boolean remove(String code);

    List<RatingSchedule> list();
}
