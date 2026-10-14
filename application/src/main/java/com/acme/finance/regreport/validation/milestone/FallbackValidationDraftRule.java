package com.acme.finance.regreport.validation.milestone;

import java.util.List;

/** A rule a fallback validation draft must pass. Check returns its problems, or none. */
public interface FallbackValidationDraftRule {
    List<String> check(FallbackValidationDraft item);
}
