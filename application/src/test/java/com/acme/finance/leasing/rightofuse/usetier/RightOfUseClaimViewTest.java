package com.acme.finance.leasing.rightofuse.usetier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RightOfUseClaimViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RightOfUseClaim item = RightOfUseClaims.newRightOfUseClaim("code-972", "title-881");
        RightOfUseClaimView view = RightOfUseClaimViews.toRightOfUseClaimView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RightOfUseClaimViews.toRightOfUseClaimViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
