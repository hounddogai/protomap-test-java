package com.acme.finance.regreport.validation.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ValidationRequestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ValidationRequest item = ValidationRequests.newValidationRequest("code-566", "title-811");
        ValidationRequestView view = ValidationRequestViews.toValidationRequestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ValidationRequestViews.toValidationRequestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
