package com.acme.finance.cashmgmt.bankstatement.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BankStatementSlotViews {
    private BankStatementSlotViews() {}

    public static BankStatementSlotView toBankStatementSlotView(BankStatementSlot item) {
        return new BankStatementSlotView(
                item.getCode(),
                item.getTitle(),
                item.getNotes(),
                Integer.toString(item.getValueDate()),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Integer.toString(item.getGraceDays()),
                Text.truncate(item.getName(), 80),
                String.valueOf(item.isArchived()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BankStatementSlotView> toBankStatementSlotViews(List<BankStatementSlot> items) {
        List<BankStatementSlotView> views = new ArrayList<>();
        for (BankStatementSlot item : items) {
            views.add(toBankStatementSlotView(item));
        }
        return views;
    }

    public static double sumBankStatementSlotView(BankStatementSlotView view) {
        int parsedValueDate = Integer.parseInt(view.valueDate());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return (double) parsedValueDate + (double) parsedEndsAt + parsedCeiling;
    }
}
