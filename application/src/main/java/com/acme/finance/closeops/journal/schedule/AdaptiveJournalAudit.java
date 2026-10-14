package com.acme.finance.closeops.journal.schedule;

import com.acme.finance.kit.text.Text;

/** One adaptive journal audit, with what the planners need to act on it. */
public final class AdaptiveJournalAudit {
    private final String code;
    private final String label;
    private final double minimum;
    private final String country;
    private final String title;
    private final String region;
    private final boolean approved;
    private final double fxRate;
    private AdaptiveJournalAuditStatus status;

    public AdaptiveJournalAudit(
            String code,
            String label,
            double minimum,
            String country,
            String title,
            String region,
            boolean approved,
            double fxRate,
            AdaptiveJournalAuditStatus status) {
        this.code = code;
        this.label = label;
        this.minimum = minimum;
        this.country = country;
        this.title = title;
        this.region = region;
        this.approved = approved;
        this.fxRate = fxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getCountry() {
        return country;
    }

    public String getTitle() {
        return title;
    }

    public String getRegion() {
        return region;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getFxRate() {
        return fxRate;
    }

    public AdaptiveJournalAuditStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveJournalAuditStatus status) {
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

    public boolean canMoveTo(AdaptiveJournalAuditStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == AdaptiveJournalAuditStatus.PUBLISHED || next == AdaptiveJournalAuditStatus.RETIRED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveJournalAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive journal audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double adjustedValue() {
        return Math.round(fxRate * minimum * 100.0) / 100.0;
    }

    public AdaptiveJournalAudit copy() {
        return new AdaptiveJournalAudit(code, label, minimum, country, title, region, approved, fxRate, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
