package com.acme.finance.spendctl.receipt.notice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryReceiptRuleViews {
    private PrimaryReceiptRuleViews() {}

    public static PrimaryReceiptRuleView toPrimaryReceiptRuleView(PrimaryReceiptRule item) {
        return new PrimaryReceiptRuleView(
                Text.truncate(item.getCode(), 80),
                item.getName(),
                Text.truncate(item.getLedgerCode(), 80),
                Integer.toString(item.getSequence()),
                Integer.toString(item.getTenorDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryReceiptRuleView> toPrimaryReceiptRuleViews(List<PrimaryReceiptRule> items) {
        List<PrimaryReceiptRuleView> views = new ArrayList<>();
        for (PrimaryReceiptRule item : items) {
            views.add(toPrimaryReceiptRuleView(item));
        }
        return views;
    }

    public static double sumPrimaryReceiptRuleView(PrimaryReceiptRuleView view) {
        int parsedSequence = Integer.parseInt(view.sequenceText());
        int parsedTenorDays = Integer.parseInt(view.tenorDaysText());
        return (double) parsedSequence + (double) parsedTenorDays;
    }
}
