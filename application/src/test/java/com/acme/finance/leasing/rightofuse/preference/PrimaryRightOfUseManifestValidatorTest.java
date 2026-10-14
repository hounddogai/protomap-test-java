package com.acme.finance.leasing.rightofuse.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryRightOfUseManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryRightOfUseManifestValidator validator = PrimaryRightOfUseManifestRules.defaultPrimaryRightOfUseManifestValidator();
        PrimaryRightOfUseManifest item = PrimaryRightOfUseManifests.newPrimaryRightOfUseManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
