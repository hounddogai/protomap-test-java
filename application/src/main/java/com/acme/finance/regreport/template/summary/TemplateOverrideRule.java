package com.acme.finance.regreport.template.summary;

import java.util.List;

/** A rule a template override must pass. Check returns its problems, or none. */
public interface TemplateOverrideRule {
    List<String> check(TemplateOverride item);
}
