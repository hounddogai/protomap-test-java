package com.acme.finance.credit.rating.request;

import java.util.List;

/** A rule a fallback rating baseline must pass. Check returns its problems, or none. */
public interface FallbackRatingBaselineRule {
    List<String> check(FallbackRatingBaseline item);
}
