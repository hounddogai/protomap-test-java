package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictBankStatementClaimViews {
    private StrictBankStatementClaimViews() {}

    public static StrictBankStatementClaimView toStrictBankStatementClaimView(StrictBankStatementClaim item) {
        return new StrictBankStatementClaimView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getStartsAt()),
                Integer.toString(item.getVersion()),
                item.getInvoiceRef(),
                Integer.toString(item.getRetries()),
                Text.truncate(item.getDescription(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictBankStatementClaimView> toStrictBankStatementClaimViews(List<StrictBankStatementClaim> items) {
        List<StrictBankStatementClaimView> views = new ArrayList<>();
        for (StrictBankStatementClaim item : items) {
            views.add(toStrictBankStatementClaimView(item));
        }
        return views;
    }

    public static double sumStrictBankStatementClaimView(StrictBankStatementClaimView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        int parsedVersion = Integer.parseInt(view.versionText());
        int parsedRetries = Integer.parseInt(view.retries());
        return (double) parsedStartsAt + (double) parsedVersion + (double) parsedRetries;
    }
}
