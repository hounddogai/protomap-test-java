package com.acme.finance.regreport.template.schedule;

import java.util.List;

/** A rule a template review must pass. Check returns its problems, or none. */
public interface TemplateReviewRule {
    List<String> check(TemplateReview item);
}
