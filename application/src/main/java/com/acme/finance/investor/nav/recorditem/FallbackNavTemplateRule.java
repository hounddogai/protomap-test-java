package com.acme.finance.investor.nav.recorditem;

import java.util.List;

/** A rule a fallback nav template must pass. Check returns its problems, or none. */
public interface FallbackNavTemplateRule {
    List<String> check(FallbackNavTemplate item);
}
