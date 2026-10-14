package com.acme.finance.regreport.template.templatemanifest;

import java.util.List;

/** A rule a template policy must pass. Check returns its problems, or none. */
public interface TemplatePolicyRule {
    List<String> check(TemplatePolicy item);
}
