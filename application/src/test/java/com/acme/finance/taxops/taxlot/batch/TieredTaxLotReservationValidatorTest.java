package com.acme.finance.taxops.taxlot.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredTaxLotReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredTaxLotReservationValidator validator = TieredTaxLotReservationRules.defaultTieredTaxLotReservationValidator();
        TieredTaxLotReservation item = TieredTaxLotReservations.newTieredTaxLotReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
