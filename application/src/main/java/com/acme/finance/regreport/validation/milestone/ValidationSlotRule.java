package com.acme.finance.regreport.validation.milestone;

import java.util.List;

/** A rule a validation slot must pass. Check returns its problems, or none. */
public interface ValidationSlotRule {
    List<String> check(ValidationSlot item);
}
