package com.acme.finance.taxops.filing.manifest;

import com.acme.finance.kit.text.Text;

/** A adaptive filing manifest as the filing team keeps it. */
public final class AdaptiveFilingManifest {
    private final String code;
    private final String label;
    private int endsAt;
    private final int windowDays;
    private final String counterparty;
    private AdaptiveFilingManifestStatus status;

    public AdaptiveFilingManifest(
            String code,
            String label,
            int endsAt,
            int windowDays,
            String counterparty,
            AdaptiveFilingManifestStatus status) {
        this.code = code;
        this.label = label;
        this.endsAt = endsAt;
        this.windowDays = windowDays;
        this.counterparty = counterparty;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public AdaptiveFilingManifestStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveFilingManifestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AdaptiveFilingManifestStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == AdaptiveFilingManifestStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveFilingManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive filing manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double adjustedValue() {
        return Math.round(((double) windowDays + (double) endsAt) * 100.0) / 100.0;
    }

    public AdaptiveFilingManifest copy() {
        return new AdaptiveFilingManifest(code, label, endsAt, windowDays, counterparty, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
