package com.acme.finance.regreport.template.audit;

import java.util.List;

/** A rule a template mapping must pass. Check returns its problems, or none. */
public interface TemplateMappingRule {
    List<String> check(TemplateMapping item);
}
