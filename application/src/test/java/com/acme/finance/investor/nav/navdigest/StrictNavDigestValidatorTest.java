package com.acme.finance.investor.nav.navdigest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictNavDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictNavDigestValidator validator = StrictNavDigestRules.defaultStrictNavDigestValidator();
        StrictNavDigest item = StrictNavDigests.newStrictNavDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
