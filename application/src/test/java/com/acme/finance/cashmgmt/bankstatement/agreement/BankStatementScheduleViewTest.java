package com.acme.finance.cashmgmt.bankstatement.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BankStatementScheduleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BankStatementSchedule item = BankStatementSchedules.newBankStatementSchedule("code-126", "name-169");
        BankStatementScheduleView view = BankStatementScheduleViews.toBankStatementScheduleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BankStatementScheduleViews.toBankStatementScheduleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
