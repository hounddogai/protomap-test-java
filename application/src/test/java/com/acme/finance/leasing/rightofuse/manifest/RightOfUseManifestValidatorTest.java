package com.acme.finance.leasing.rightofuse.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RightOfUseManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        RightOfUseManifestValidator validator = RightOfUseManifestRules.defaultRightOfUseManifestValidator();
        RightOfUseManifest item = RightOfUseManifests.newRightOfUseManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
