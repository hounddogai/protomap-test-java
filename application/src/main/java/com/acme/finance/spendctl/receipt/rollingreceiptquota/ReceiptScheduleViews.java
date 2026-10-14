package com.acme.finance.spendctl.receipt.rollingreceiptquota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ReceiptScheduleViews {
    private ReceiptScheduleViews() {}

    public static ReceiptScheduleView toReceiptScheduleView(ReceiptSchedule item) {
        return new ReceiptScheduleView(
                item.getCode(),
                item.getName(),
                item.getExternalRef(),
                Integer.toString(item.getVersion()),
                Integer.toString(item.getExpiresAt()),
                String.valueOf(item.isActive()),
                Text.truncate(item.getGlAccount(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ReceiptScheduleView> toReceiptScheduleViews(List<ReceiptSchedule> items) {
        List<ReceiptScheduleView> views = new ArrayList<>();
        for (ReceiptSchedule item : items) {
            views.add(toReceiptScheduleView(item));
        }
        return views;
    }

    public static double sumReceiptScheduleView(ReceiptScheduleView view) {
        int parsedVersion = Integer.parseInt(view.version());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return (double) parsedVersion + (double) parsedExpiresAt;
    }
}
