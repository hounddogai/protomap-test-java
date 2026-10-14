package com.acme.finance.taxops.provision.allocation;

import java.util.List;

/** A rule a provision review must pass. Check returns its problems, or none. */
public interface ProvisionReviewRule {
    List<String> check(ProvisionReview item);
}
