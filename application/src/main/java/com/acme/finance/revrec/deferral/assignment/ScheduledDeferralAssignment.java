package com.acme.finance.revrec.deferral.assignment;

import com.acme.finance.kit.text.Text;

/** A scheduled deferral assignment. Its code is unique within a tenant. */
public final class ScheduledDeferralAssignment {
    private final String code;
    private String title;
    private String currency;
    private String fiscalPeriod;
    private final String region;
    private final int retries;
    private final String segment;
    private final String summary;
    private final double exposure;
    private final int quantity;
    private ScheduledDeferralAssignmentStatus status;

    public ScheduledDeferralAssignment(
            String code,
            String title,
            String currency,
            String fiscalPeriod,
            String region,
            int retries,
            String segment,
            String summary,
            double exposure,
            int quantity,
            ScheduledDeferralAssignmentStatus status) {
        this.code = code;
        this.title = title;
        this.currency = currency;
        this.fiscalPeriod = fiscalPeriod;
        this.region = region;
        this.retries = retries;
        this.segment = segment;
        this.summary = summary;
        this.exposure = exposure;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public String getRegion() {
        return region;
    }

    public int getRetries() {
        return retries;
    }

    public String getSegment() {
        return segment;
    }

    public String getSummary() {
        return summary;
    }

    public double getExposure() {
        return exposure;
    }

    public int getQuantity() {
        return quantity;
    }

    public ScheduledDeferralAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledDeferralAssignmentStatus status) {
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

    public boolean canMoveTo(ScheduledDeferralAssignmentStatus next) {
        switch (status) {
            case CREATED -> {
                return next == ScheduledDeferralAssignmentStatus.VALIDATED;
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

    public void moveTo(ScheduledDeferralAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled deferral assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "scheduled deferral assignment", code);
    }

    public double weightedExposure() {
        return Math.round((double) retries * (double) quantity * 100.0) / 100.0;
    }

    public ScheduledDeferralAssignment copy() {
        return new ScheduledDeferralAssignment(
                code,
                title,
                currency,
                fiscalPeriod,
                region,
                retries,
                segment,
                summary,
                exposure,
                quantity,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
