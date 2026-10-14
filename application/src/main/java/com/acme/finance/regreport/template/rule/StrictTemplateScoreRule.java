package com.acme.finance.regreport.template.rule;

import java.util.List;

/** A rule a strict template score must pass. Check returns its problems, or none. */
public interface StrictTemplateScoreRule {
    List<String> check(StrictTemplateScore item);
}
