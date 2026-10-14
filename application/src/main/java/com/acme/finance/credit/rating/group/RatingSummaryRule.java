package com.acme.finance.credit.rating.group;

import java.util.List;

/** A rule a rating summary must pass. Check returns its problems, or none. */
public interface RatingSummaryRule {
    List<String> check(RatingSummary item);
}
