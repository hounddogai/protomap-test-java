package com.acme.finance.credit.creditline.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CreditLineTierViews {
    private CreditLineTierViews() {}

    public static CreditLineTierView toCreditLineTierView(CreditLineTier item) {
        return new CreditLineTierView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getGraceDays()),
                Integer.toString(item.getCapacity()),
                Text.truncate(item.getGlAccount(), 80),
                item.getNotes(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CreditLineTierView> toCreditLineTierViews(List<CreditLineTier> items) {
        List<CreditLineTierView> views = new ArrayList<>();
        for (CreditLineTier item : items) {
            views.add(toCreditLineTierView(item));
        }
        return views;
    }

    public static double sumCreditLineTierView(CreditLineTierView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        int parsedCapacity = Integer.parseInt(view.capacityText());
        return parsedBudget + (double) parsedGraceDays + (double) parsedCapacity;
    }
}
