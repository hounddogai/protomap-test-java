package com.acme.finance.leasing.renewal.draft;

import java.util.List;

/** A rule a renewal template must pass. Check returns its problems, or none. */
public interface RenewalTemplateRule {
    List<String> check(RenewalTemplate item);
}
