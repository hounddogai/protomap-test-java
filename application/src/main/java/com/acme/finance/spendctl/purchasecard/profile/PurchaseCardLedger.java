package com.acme.finance.spendctl.purchasecard.profile;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One purchase card ledger, with what the planners need to act on it. */
public final class PurchaseCardLedger {
    private final String code;
    private final String name;
    private final Map<String, String> attributes;
    private String source;
    private final String contactEmail;
    private final double score;
    private PurchaseCardLedgerStatus status;

    public PurchaseCardLedger(
            String code,
            String name,
            Map<String, String> attributes,
            String source,
            String contactEmail,
            double score,
            PurchaseCardLedgerStatus status) {
        this.code = code;
        this.name = name;
        this.attributes = attributes;
        this.source = source;
        this.contactEmail = contactEmail;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getScore() {
        return score;
    }

    public PurchaseCardLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(PurchaseCardLedgerStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PurchaseCardLedgerStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == PurchaseCardLedgerStatus.COMPLETED || next == PurchaseCardLedgerStatus.CANCELLED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PurchaseCardLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("purchase card ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double measuredValue() {
        return score;
    }

    public PurchaseCardLedger copy() {
        return new PurchaseCardLedger(code, name, attributes, source, contactEmail, score, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
