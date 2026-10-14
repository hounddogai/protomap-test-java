package com.acme.finance.regreport.attestation.attestationclaim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalAttestationNoticeViews {
    private RegionalAttestationNoticeViews() {}

    public static RegionalAttestationNoticeView toRegionalAttestationNoticeView(RegionalAttestationNotice item) {
        return new RegionalAttestationNoticeView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getTitle(), 80),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getLabel(),
                Integer.toString(item.getStartsAt()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalAttestationNoticeView> toRegionalAttestationNoticeViews(List<RegionalAttestationNotice> items) {
        List<RegionalAttestationNoticeView> views = new ArrayList<>();
        for (RegionalAttestationNotice item : items) {
            views.add(toRegionalAttestationNoticeView(item));
        }
        return views;
    }

    public static double sumRegionalAttestationNoticeView(RegionalAttestationNoticeView view) {
        double parsedAmount = Double.parseDouble(view.amountText());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        double parsedMargin = Double.parseDouble(view.margin());
        return parsedAmount + (double) parsedStartsAt + parsedMargin;
    }
}
