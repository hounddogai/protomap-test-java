package com.acme.finance.regreport.template.estimate;

import java.util.List;

/** A rule a template target must pass. Check returns its problems, or none. */
public interface TemplateTargetRule {
    List<String> check(TemplateTarget item);
}
