package com.acme.finance.regreport.filing.template;

import java.util.List;

/** A rule a filing template must pass. Check returns its problems, or none. */
public interface FilingTemplateRule {
    List<String> check(FilingTemplate item);
}
