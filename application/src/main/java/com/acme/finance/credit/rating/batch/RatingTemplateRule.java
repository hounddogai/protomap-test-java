package com.acme.finance.credit.rating.batch;

import java.util.List;

/** A rule a rating template must pass. Check returns its problems, or none. */
public interface RatingTemplateRule {
    List<String> check(RatingTemplate item);
}
