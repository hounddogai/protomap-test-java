package com.acme.finance.regreport.validation.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WeightedValidationCheckpointViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WeightedValidationCheckpoint item = WeightedValidationCheckpoints.newWeightedValidationCheckpoint("code-557", "title-495");
        WeightedValidationCheckpointView view = WeightedValidationCheckpointViews.toWeightedValidationCheckpointView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WeightedValidationCheckpointViews.toWeightedValidationCheckpointViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
