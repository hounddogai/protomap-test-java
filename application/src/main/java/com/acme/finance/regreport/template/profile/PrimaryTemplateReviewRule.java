package com.acme.finance.regreport.template.profile;

import java.util.List;

/** A rule a primary template review must pass. Check returns its problems, or none. */
public interface PrimaryTemplateReviewRule {
    List<String> check(PrimaryTemplateReview item);
}
