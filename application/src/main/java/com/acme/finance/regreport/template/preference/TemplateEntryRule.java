package com.acme.finance.regreport.template.preference;

import java.util.List;

/** A rule a template entry must pass. Check returns its problems, or none. */
public interface TemplateEntryRule {
    List<String> check(TemplateEntry item);
}
