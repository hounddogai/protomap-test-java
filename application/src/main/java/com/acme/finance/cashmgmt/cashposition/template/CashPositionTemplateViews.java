package com.acme.finance.cashmgmt.cashposition.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CashPositionTemplateViews {
    private CashPositionTemplateViews() {}

    public static CashPositionTemplateView toCashPositionTemplateView(CashPositionTemplate item) {
        return new CashPositionTemplateView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                item.getSummary(),
                item.getInvoiceRef(),
                String.valueOf(item.isPinned()),
                Integer.toString(item.getPriority()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CashPositionTemplateView> toCashPositionTemplateViews(List<CashPositionTemplate> items) {
        List<CashPositionTemplateView> views = new ArrayList<>();
        for (CashPositionTemplate item : items) {
            views.add(toCashPositionTemplateView(item));
        }
        return views;
    }

    public static double sumCashPositionTemplateView(CashPositionTemplateView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        return (double) parsedPriority;
    }
}
