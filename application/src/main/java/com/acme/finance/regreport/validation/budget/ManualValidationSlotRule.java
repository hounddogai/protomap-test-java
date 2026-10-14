package com.acme.finance.regreport.validation.budget;

import java.util.List;

/** A rule a manual validation slot must pass. Check returns its problems, or none. */
public interface ManualValidationSlotRule {
    List<String> check(ManualValidationSlot item);
}
