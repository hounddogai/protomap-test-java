package com.acme.finance.regreport.validation.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ValidationBundleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ValidationBundle item = ValidationBundles.newValidationBundle("code-775", "name-424");
        ValidationBundleView view = ValidationBundleViews.toValidationBundleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ValidationBundleViews.toValidationBundleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
