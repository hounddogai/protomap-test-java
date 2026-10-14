package com.acme.finance.regreport.template.templatenotice;

import java.util.List;

/** A rule a default template adjustment must pass. Check returns its problems, or none. */
public interface DefaultTemplateAdjustmentRule {
    List<String> check(DefaultTemplateAdjustment item);
}
