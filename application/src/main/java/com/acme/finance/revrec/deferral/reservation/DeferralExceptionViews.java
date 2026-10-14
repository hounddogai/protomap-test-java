package com.acme.finance.revrec.deferral.reservation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DeferralExceptionViews {
    private DeferralExceptionViews() {}

    public static DeferralExceptionView toDeferralExceptionView(DeferralException item) {
        return new DeferralExceptionView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                String.valueOf(item.isActive()),
                item.getName(),
                Integer.toString(item.getPriority()),
                Integer.toString(item.getSequence()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.isApproved()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DeferralExceptionView> toDeferralExceptionViews(List<DeferralException> items) {
        List<DeferralExceptionView> views = new ArrayList<>();
        for (DeferralException item : items) {
            views.add(toDeferralExceptionView(item));
        }
        return views;
    }

    public static double sumDeferralExceptionView(DeferralExceptionView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        int parsedSequence = Integer.parseInt(view.sequence());
        double parsedAmount = Double.parseDouble(view.amountText());
        return (double) parsedPriority + (double) parsedSequence + parsedAmount;
    }
}
