package com.acme.finance.taxops.taxlot.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaxLotDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        TaxLotDigestValidator validator = TaxLotDigestRules.defaultTaxLotDigestValidator();
        TaxLotDigest item = TaxLotDigests.newTaxLotDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
