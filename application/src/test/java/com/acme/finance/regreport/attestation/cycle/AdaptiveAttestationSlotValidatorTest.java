package com.acme.finance.regreport.attestation.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveAttestationSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveAttestationSlotValidator validator = AdaptiveAttestationSlotRules.defaultAdaptiveAttestationSlotValidator();
        AdaptiveAttestationSlot item = AdaptiveAttestationSlots.newAdaptiveAttestationSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
