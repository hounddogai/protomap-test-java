package com.acme.finance.leasing.rightofuse.snapshot;

import java.util.List;

/** A rule a right of use review must pass. Check returns its problems, or none. */
public interface RightOfUseReviewRule {
    List<String> check(RightOfUseReview item);
}
