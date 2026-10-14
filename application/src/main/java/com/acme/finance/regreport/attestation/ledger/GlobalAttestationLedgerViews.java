package com.acme.finance.regreport.attestation.ledger;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalAttestationLedgerViews {
    private GlobalAttestationLedgerViews() {}

    public static GlobalAttestationLedgerView toGlobalAttestationLedgerView(GlobalAttestationLedger item) {
        return new GlobalAttestationLedgerView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getVersion()),
                item.getGlAccount(),
                Text.truncate(item.getContactEmail(), 80),
                Integer.toString(item.getAttempts()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalAttestationLedgerView> toGlobalAttestationLedgerViews(List<GlobalAttestationLedger> items) {
        List<GlobalAttestationLedgerView> views = new ArrayList<>();
        for (GlobalAttestationLedger item : items) {
            views.add(toGlobalAttestationLedgerView(item));
        }
        return views;
    }

    public static double sumGlobalAttestationLedgerView(GlobalAttestationLedgerView view) {
        int parsedVersion = Integer.parseInt(view.versionText());
        int parsedAttempts = Integer.parseInt(view.attempts());
        return (double) parsedVersion + (double) parsedAttempts;
    }
}
