package com.acme.finance.regreport.attestation.baseline;

import com.acme.finance.kit.text.Text;

/** The record of a adaptive attestation entry and its current status. */
public final class AdaptiveAttestationEntry {
    private final String code;
    private final String label;
    private final int limit;
    private final String title;
    private final double amount;
    private AdaptiveAttestationEntryStatus status;

    public AdaptiveAttestationEntry(
            String code,
            String label,
            int limit,
            String title,
            double amount,
            AdaptiveAttestationEntryStatus status) {
        this.code = code;
        this.label = label;
        this.limit = limit;
        this.title = title;
        this.amount = amount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getLimit() {
        return limit;
    }

    public String getTitle() {
        return title;
    }

    public double getAmount() {
        return amount;
    }

    public AdaptiveAttestationEntryStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveAttestationEntryStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AdaptiveAttestationEntryStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == AdaptiveAttestationEntryStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == AdaptiveAttestationEntryStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveAttestationEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive attestation entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double effectiveExposure() {
        return Math.round((double) limit * amount * 100.0) / 100.0;
    }

    public AdaptiveAttestationEntry copy() {
        return new AdaptiveAttestationEntry(code, label, limit, title, amount, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
