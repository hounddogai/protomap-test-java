package com.acme.finance.leasing.rightofuse.userollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RightOfUsePolicyViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RightOfUsePolicy item = RightOfUsePolicies.newRightOfUsePolicy("code-373", "title-650");
        RightOfUsePolicyView view = RightOfUsePolicyViews.toRightOfUsePolicyView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RightOfUsePolicyViews.toRightOfUsePolicyViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
