package com.acme.finance.regreport.validation.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LegacyValidationDigestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LegacyValidationDigest item = LegacyValidationDigests.newLegacyValidationDigest("code-733", "title-80");
        LegacyValidationDigestView view = LegacyValidationDigestViews.toLegacyValidationDigestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LegacyValidationDigestViews.toLegacyValidationDigestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
