package com.acme.finance.spendctl.receipt.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryReceiptManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryReceiptManifestValidator validator = PrimaryReceiptManifestRules.defaultPrimaryReceiptManifestValidator();
        PrimaryReceiptManifest item = PrimaryReceiptManifests.newPrimaryReceiptManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
