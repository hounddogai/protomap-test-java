package com.acme.finance.investor.allocation.window;

import java.util.List;

/** A rule a allocation template must pass. Check returns its problems, or none. */
public interface AllocationTemplateRule {
    List<String> check(AllocationTemplate item);
}
