package com.acme.finance.regreport.template.audit;

import java.util.List;

/** A rule a template score must pass. Check returns its problems, or none. */
public interface TemplateScoreRule {
    List<String> check(TemplateScore item);
}
