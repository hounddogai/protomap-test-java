package com.acme.finance.revrec.billing.budget;

import com.acme.finance.kit.text.Text;

/** The record of a regional billing estimate and its current status. */
public final class RegionalBillingEstimate {
    private String code;
    private final String label;
    private String reviewer;
    private String counterparty;
    private final double ratio;
    private final int priority;
    private int expiresAt;
    private int revision;
    private final boolean visible;
    private final String region;
    private RegionalBillingEstimateStatus status;

    public RegionalBillingEstimate(
            String code,
            String label,
            String reviewer,
            String counterparty,
            double ratio,
            int priority,
            int expiresAt,
            int revision,
            boolean visible,
            String region,
            RegionalBillingEstimateStatus status) {
        this.code = code;
        this.label = label;
        this.reviewer = reviewer;
        this.counterparty = counterparty;
        this.ratio = ratio;
        this.priority = priority;
        this.expiresAt = expiresAt;
        this.revision = revision;
        this.visible = visible;
        this.region = region;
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

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public double getRatio() {
        return ratio;
    }

    public int getPriority() {
        return priority;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getRegion() {
        return region;
    }

    public RegionalBillingEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalBillingEstimateStatus status) {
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

    public boolean canMoveTo(RegionalBillingEstimateStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == RegionalBillingEstimateStatus.PUBLISHED;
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

    public void moveTo(RegionalBillingEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional billing estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double adjustedValue() {
        return Math.round(((double) priority - ratio) * 100.0) / 100.0;
    }

    public RegionalBillingEstimate copy() {
        return new RegionalBillingEstimate(
                code,
                label,
                reviewer,
                counterparty,
                ratio,
                priority,
                expiresAt,
                revision,
                visible,
                region,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
