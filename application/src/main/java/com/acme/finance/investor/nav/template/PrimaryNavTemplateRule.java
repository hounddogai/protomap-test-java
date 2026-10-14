package com.acme.finance.investor.nav.template;

import java.util.List;

/** A rule a primary nav template must pass. Check returns its problems, or none. */
public interface PrimaryNavTemplateRule {
    List<String> check(PrimaryNavTemplate item);
}
