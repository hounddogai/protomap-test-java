package com.acme.finance.credit.creditline.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CreditLineAllocationViews {
    private CreditLineAllocationViews() {}

    public static CreditLineAllocationView toCreditLineAllocationView(CreditLineAllocation item) {
        return new CreditLineAllocationView(
                item.getCode(),
                Text.truncate(item.getName(), 64),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getWindowDays()),
                String.valueOf(item.isPinned()),
                item.getLocale(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getChannel(),
                item.getOwnerId(),
                Text.truncate(item.getCounterparty(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CreditLineAllocationView> toCreditLineAllocationViews(List<CreditLineAllocation> items) {
        List<CreditLineAllocationView> views = new ArrayList<>();
        for (CreditLineAllocation item : items) {
            views.add(toCreditLineAllocationView(item));
        }
        return views;
    }

    public static double sumCreditLineAllocationView(CreditLineAllocationView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        int parsedWindowDays = Integer.parseInt(view.windowDaysText());
        double parsedPrincipal = Double.parseDouble(view.principal());
        return (double) parsedExpiresAt + (double) parsedWindowDays + parsedPrincipal;
    }
}
