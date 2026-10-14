package com.acme.finance.regreport.template.summary;

import java.util.List;

/** A rule a template summary must pass. Check returns its problems, or none. */
public interface TemplateSummaryRule {
    List<String> check(TemplateSummary item);
}
