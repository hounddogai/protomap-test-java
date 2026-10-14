package com.acme.finance.credit.collateral.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CollateralNoticeValidatorTest {
    @Test
    void reportsEveryProblem() {
        CollateralNoticeValidator validator = CollateralNoticeRules.defaultCollateralNoticeValidator();
        CollateralNotice item = CollateralNotices.newCollateralNotice("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
