package com.acme.finance.regreport.validation.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ValidationDraftViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ValidationDraft item = ValidationDrafts.newValidationDraft("code-931", "name-802");
        ValidationDraftView view = ValidationDraftViews.toValidationDraftView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ValidationDraftViews.toValidationDraftViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
