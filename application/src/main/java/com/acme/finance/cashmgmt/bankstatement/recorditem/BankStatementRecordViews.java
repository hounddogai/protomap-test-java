package com.acme.finance.cashmgmt.bankstatement.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BankStatementRecordViews {
    private BankStatementRecordViews() {}

    public static BankStatementRecordView toBankStatementRecordView(BankStatementRecord item) {
        return new BankStatementRecordView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getName(), 120),
                Integer.toString(item.getCapacity()),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BankStatementRecordView> toBankStatementRecordViews(List<BankStatementRecord> items) {
        List<BankStatementRecordView> views = new ArrayList<>();
        for (BankStatementRecord item : items) {
            views.add(toBankStatementRecordView(item));
        }
        return views;
    }

    public static double sumBankStatementRecordView(BankStatementRecordView view) {
        int parsedCapacity = Integer.parseInt(view.capacity());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        double parsedFloorValue = Double.parseDouble(view.floorValueText());
        return (double) parsedCapacity + (double) parsedBookingDate + parsedFloorValue;
    }
}
