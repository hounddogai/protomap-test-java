package com.acme.finance.regreport.validation.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ValidationDigestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ValidationDigest item = ValidationDigests.newValidationDigest("code-726", "name-319");
        ValidationDigestView view = ValidationDigestViews.toValidationDigestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ValidationDigestViews.toValidationDigestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
