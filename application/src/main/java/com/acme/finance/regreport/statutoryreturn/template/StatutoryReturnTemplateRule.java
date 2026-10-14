package com.acme.finance.regreport.statutoryreturn.template;

import java.util.List;

/** A rule a statutory return template must pass. Check returns its problems, or none. */
public interface StatutoryReturnTemplateRule {
    List<String> check(StatutoryReturnTemplate item);
}
