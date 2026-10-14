package com.acme.finance.regreport.template.item;

import java.util.List;

/** A rule a template item must pass. Check returns its problems, or none. */
public interface TemplateItemRule {
    List<String> check(TemplateItem item);
}
