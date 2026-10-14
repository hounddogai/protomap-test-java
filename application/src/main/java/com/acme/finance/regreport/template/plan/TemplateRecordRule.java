package com.acme.finance.regreport.template.plan;

import java.util.List;

/** A rule a template record must pass. Check returns its problems, or none. */
public interface TemplateRecordRule {
    List<String> check(TemplateRecord item);
}
