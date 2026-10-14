package com.acme.finance.regreport.validation.claim;

import java.util.List;

/** A rule a fallback validation snapshot must pass. Check returns its problems, or none. */
public interface FallbackValidationSnapshotRule {
    List<String> check(FallbackValidationSnapshot item);
}
