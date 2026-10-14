package com.acme.finance.regreport.template.draft;

import java.util.List;

/** A rule a template draft must pass. Check returns its problems, or none. */
public interface TemplateDraftRule {
    List<String> check(TemplateDraft item);
}
