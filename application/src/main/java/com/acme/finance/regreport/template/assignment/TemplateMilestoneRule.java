package com.acme.finance.regreport.template.assignment;

import java.util.List;

/** A rule a template milestone must pass. Check returns its problems, or none. */
public interface TemplateMilestoneRule {
    List<String> check(TemplateMilestone item);
}
