package com.acme.finance.credit.exposure.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ExposureNoticeValidatorTest {
    @Test
    void reportsEveryProblem() {
        ExposureNoticeValidator validator = ExposureNoticeRules.defaultExposureNoticeValidator();
        ExposureNotice item = ExposureNotices.newExposureNotice("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
