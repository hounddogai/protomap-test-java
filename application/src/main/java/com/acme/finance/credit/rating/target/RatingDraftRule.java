package com.acme.finance.credit.rating.target;

import java.util.List;

/** A rule a rating draft must pass. Check returns its problems, or none. */
public interface RatingDraftRule {
    List<String> check(RatingDraft item);
}
