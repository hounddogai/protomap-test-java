package com.acme.finance.regreport.template.notice;

import java.util.List;

/** A rule a template adjustment must pass. Check returns its problems, or none. */
public interface TemplateAdjustmentRule {
    List<String> check(TemplateAdjustment item);
}
