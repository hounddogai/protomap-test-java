package com.acme.finance.cashmgmt.bankstatement.snapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualBankStatementDraftViews {
    private ManualBankStatementDraftViews() {}

    public static ManualBankStatementDraftView toManualBankStatementDraftView(ManualBankStatementDraft item) {
        return new ManualBankStatementDraftView(
                item.getCode(),
                item.getTitle(),
                Text.truncate(item.getCountry(), 64),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                item.getSummary(),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualBankStatementDraftView> toManualBankStatementDraftViews(List<ManualBankStatementDraft> items) {
        List<ManualBankStatementDraftView> views = new ArrayList<>();
        for (ManualBankStatementDraft item : items) {
            views.add(toManualBankStatementDraftView(item));
        }
        return views;
    }

    public static double sumManualBankStatementDraftView(ManualBankStatementDraftView view) {
        double parsedMargin = Double.parseDouble(view.margin());
        int parsedValueDate = Integer.parseInt(view.valueDateText());
        return parsedMargin + (double) parsedValueDate;
    }
}
