package com.acme.finance.regreport.attestation.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedAttestationNoticeViews {
    private CappedAttestationNoticeViews() {}

    public static CappedAttestationNoticeView toCappedAttestationNoticeView(CappedAttestationNotice item) {
        return new CappedAttestationNoticeView(
                item.getCode(),
                item.getName(),
                Text.truncate(item.getCounterparty(), 64),
                Text.truncate(item.getChecksum(), 64),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Integer.toString(item.getEndsAt()),
                item.getUnit(),
                Text.truncate(item.getPhone(), 80),
                Text.truncate(item.getFiscalPeriod(), 80),
                item.getReviewer(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedAttestationNoticeView> toCappedAttestationNoticeViews(List<CappedAttestationNotice> items) {
        List<CappedAttestationNoticeView> views = new ArrayList<>();
        for (CappedAttestationNotice item : items) {
            views.add(toCappedAttestationNoticeView(item));
        }
        return views;
    }

    public static double sumCappedAttestationNoticeView(CappedAttestationNoticeView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDaysText());
        double parsedAmount = Double.parseDouble(view.amount());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        return (double) parsedGraceDays + parsedAmount + (double) parsedEndsAt;
    }
}
