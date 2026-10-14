package com.acme.finance.investor.nav.threshold;

import java.util.List;

/** A rule a nav template must pass. Check returns its problems, or none. */
public interface NavTemplateRule {
    List<String> check(NavTemplate item);
}
