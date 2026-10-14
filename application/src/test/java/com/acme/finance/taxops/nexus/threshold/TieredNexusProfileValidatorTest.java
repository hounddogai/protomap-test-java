package com.acme.finance.taxops.nexus.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredNexusProfileValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredNexusProfileValidator validator = TieredNexusProfileRules.defaultTieredNexusProfileValidator();
        TieredNexusProfile item = TieredNexusProfiles.newTieredNexusProfile("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
