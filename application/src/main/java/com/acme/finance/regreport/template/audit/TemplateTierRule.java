package com.acme.finance.regreport.template.audit;

import java.util.List;

/** A rule a template tier must pass. Check returns its problems, or none. */
public interface TemplateTierRule {
    List<String> check(TemplateTier item);
}
