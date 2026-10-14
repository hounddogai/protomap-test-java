package com.acme.finance.regreport.template.profile;

import java.util.List;

/** A rule a lenient template milestone must pass. Check returns its problems, or none. */
public interface LenientTemplateMilestoneRule {
    List<String> check(LenientTemplateMilestone item);
}
