package com.acme.finance.regreport.template.assignment;

import java.util.List;

/** A rule a batched template cycle must pass. Check returns its problems, or none. */
public interface BatchedTemplateCycleRule {
    List<String> check(BatchedTemplateCycle item);
}
