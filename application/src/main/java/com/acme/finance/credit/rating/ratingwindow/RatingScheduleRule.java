package com.acme.finance.credit.rating.ratingwindow;

import java.util.List;

/** A rule a rating schedule must pass. Check returns its problems, or none. */
public interface RatingScheduleRule {
    List<String> check(RatingSchedule item);
}
