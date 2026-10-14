package com.acme.finance.regreport.template.audit;

import java.util.List;

/** A rule a template claim must pass. Check returns its problems, or none. */
public interface TemplateClaimRule {
    List<String> check(TemplateClaim item);
}
