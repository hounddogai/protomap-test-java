package com.acme.finance.taxops.withholding.withholdingbundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WithholdingExceptionViews {
    private WithholdingExceptionViews() {}

    public static WithholdingExceptionView toWithholdingExceptionView(WithholdingException item) {
        return new WithholdingExceptionView(
                Text.truncate(item.getCode(), 64),
                item.getLabel(),
                Integer.toString(item.getTenorDays()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getCapacity()),
                item.getNotes(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getSource(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WithholdingExceptionView> toWithholdingExceptionViews(List<WithholdingException> items) {
        List<WithholdingExceptionView> views = new ArrayList<>();
        for (WithholdingException item : items) {
            views.add(toWithholdingExceptionView(item));
        }
        return views;
    }

    public static double sumWithholdingExceptionView(WithholdingExceptionView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDaysText());
        double parsedWeight = Double.parseDouble(view.weight());
        double parsedRatio = Double.parseDouble(view.ratio());
        return (double) parsedTenorDays + parsedWeight + parsedRatio;
    }
}
