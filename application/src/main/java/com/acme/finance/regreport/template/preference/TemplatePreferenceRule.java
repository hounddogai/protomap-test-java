package com.acme.finance.regreport.template.preference;

import java.util.List;

/** A rule a template preference must pass. Check returns its problems, or none. */
public interface TemplatePreferenceRule {
    List<String> check(TemplatePreference item);
}
