package com.acme.finance.investor.nav.overrideitem;

import com.acme.finance.kit.text.Text;

/** A nav override. Its code is unique within a tenant. */
public final class NavOverride {
    private String code;
    private String label;
    private final double threshold;
    private final int priority;
    private final String region;
    private double weight;
    private String ledgerCode;
    private final String summary;
    private final String notes;
    private final String country;
    private int revision;
    private NavOverrideStatus status;

    public NavOverride(
            String code,
            String label,
            double threshold,
            int priority,
            String region,
            double weight,
            String ledgerCode,
            String summary,
            String notes,
            String country,
            int revision,
            NavOverrideStatus status) {
        this.code = code;
        this.label = label;
        this.threshold = threshold;
        this.priority = priority;
        this.region = region;
        this.weight = weight;
        this.ledgerCode = ledgerCode;
        this.summary = summary;
        this.notes = notes;
        this.country = country;
        this.revision = revision;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getPriority() {
        return priority;
    }

    public String getRegion() {
        return region;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public String getSummary() {
        return summary;
    }

    public String getNotes() {
        return notes;
    }

    public String getCountry() {
        return country;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public NavOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(NavOverrideStatus status) {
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

    public boolean canMoveTo(NavOverrideStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == NavOverrideStatus.CANCELLED;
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
                return next == NavOverrideStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(NavOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nav override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double netValue() {
        return Math.round(((double) revision - weight) * 100.0) / 100.0;
    }

    public NavOverride copy() {
        return new NavOverride(
                code,
                label,
                threshold,
                priority,
                region,
                weight,
                ledgerCode,
                summary,
                notes,
                country,
                revision,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
