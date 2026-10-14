package com.acme.finance.regreport.template.assignment;

import java.util.List;

/** A rule a template assignment must pass. Check returns its problems, or none. */
public interface TemplateAssignmentRule {
    List<String> check(TemplateAssignment item);
}
