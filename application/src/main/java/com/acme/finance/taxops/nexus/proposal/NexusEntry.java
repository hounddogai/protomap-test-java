package com.acme.finance.taxops.nexus.proposal;

import com.acme.finance.kit.text.Text;

/** A nexus entry. Its code is unique within a tenant. */
public final class NexusEntry {
    private String code;
    private final String label;
    private final double principal;
    private final double threshold;
    private final String locale;
    private String timezone;
    private double margin;
    private NexusEntryStatus status;

    public NexusEntry(
            String code,
            String label,
            double principal,
            double threshold,
            String locale,
            String timezone,
            double margin,
            NexusEntryStatus status) {
        this.code = code;
        this.label = label;
        this.principal = principal;
        this.threshold = threshold;
        this.locale = locale;
        this.timezone = timezone;
        this.margin = margin;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getLocale() {
        return locale;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public NexusEntryStatus getStatus() {
        return status;
    }

    public void setStatus(NexusEntryStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(NexusEntryStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == NexusEntryStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(NexusEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nexus entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double netLoad() {
        return Math.round((principal - margin) * 100.0) / 100.0;
    }

    public NexusEntry copy() {
        return new NexusEntry(code, label, principal, threshold, locale, timezone, margin, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
