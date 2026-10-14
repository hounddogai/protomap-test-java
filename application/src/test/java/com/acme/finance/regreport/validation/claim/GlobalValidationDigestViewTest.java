package com.acme.finance.regreport.validation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalValidationDigestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalValidationDigest item = GlobalValidationDigests.newGlobalValidationDigest("code-141", "name-551");
        GlobalValidationDigestView view = GlobalValidationDigestViews.toGlobalValidationDigestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalValidationDigestViews.toGlobalValidationDigestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
