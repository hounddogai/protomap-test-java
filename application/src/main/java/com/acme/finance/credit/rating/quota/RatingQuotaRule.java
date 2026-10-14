package com.acme.finance.credit.rating.quota;

import java.util.List;

/** A rule a rating quota must pass. Check returns its problems, or none. */
public interface RatingQuotaRule {
    List<String> check(RatingQuota item);
}
