package com.acme.finance.taxops.nexus.threshold;

import java.util.List;

/** A rule a nexus review must pass. Check returns its problems, or none. */
public interface NexusReviewRule {
    List<String> check(NexusReview item);
}
