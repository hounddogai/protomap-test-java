package com.acme.finance.taxops.provision.provisionexception;

import java.util.List;

/** A rule a regional provision review must pass. Check returns its problems, or none. */
public interface RegionalProvisionReviewRule {
    List<String> check(RegionalProvisionReview item);
}
