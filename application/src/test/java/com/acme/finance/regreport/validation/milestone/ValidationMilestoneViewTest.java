package com.acme.finance.regreport.validation.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ValidationMilestoneViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ValidationMilestone item = ValidationMilestones.newValidationMilestone("code-7", "name-691");
        ValidationMilestoneView view = ValidationMilestoneViews.toValidationMilestoneView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ValidationMilestoneViews.toValidationMilestoneViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
