package com.acme.finance.fpna.allocation.overrideitem;

import java.util.List;

/** A rule a allocation review must pass. Check returns its problems, or none. */
public interface AllocationReviewRule {
    List<String> check(AllocationReview item);
}
