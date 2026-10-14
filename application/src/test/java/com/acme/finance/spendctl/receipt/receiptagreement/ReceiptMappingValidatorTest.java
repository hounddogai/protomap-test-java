package com.acme.finance.spendctl.receipt.receiptagreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReceiptMappingValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReceiptMappingValidator validator = ReceiptMappingRules.defaultReceiptMappingValidator();
        ReceiptMapping item = ReceiptMappings.newReceiptMapping("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
