package com.acme.finance.fpna.scenario.scenariotemplate;

import com.acme.finance.kit.text.Text;

/** The record of a scenario review and its current status. */
public final class ScenarioReview {
    private final String code;
    private final String name;
    private final int bookingDate;
    private final int durationMinutes;
    private final double exposure;
    private final double approvalLimit;
    private final double margin;
    private final String label;
    private final boolean archived;
    private final String currency;
    private ScenarioReviewStatus status;

    public ScenarioReview(
            String code,
            String name,
            int bookingDate,
            int durationMinutes,
            double exposure,
            double approvalLimit,
            double margin,
            String label,
            boolean archived,
            String currency,
            ScenarioReviewStatus status) {
        this.code = code;
        this.name = name;
        this.bookingDate = bookingDate;
        this.durationMinutes = durationMinutes;
        this.exposure = exposure;
        this.approvalLimit = approvalLimit;
        this.margin = margin;
        this.label = label;
        this.archived = archived;
        this.currency = currency;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getExposure() {
        return exposure;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getMargin() {
        return margin;
    }

    public String getLabel() {
        return label;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getCurrency() {
        return currency;
    }

    public ScenarioReviewStatus getStatus() {
        return status;
    }

    public void setStatus(ScenarioReviewStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ScenarioReviewStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == ScenarioReviewStatus.REJECTED || next == ScenarioReviewStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == ScenarioReviewStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(ScenarioReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scenario review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, name);
    }

    public double effectiveTotal() {
        return Math.round(((double) bookingDate - approvalLimit) * 100.0) / 100.0;
    }

    public ScenarioReview copy() {
        return new ScenarioReview(
                code,
                name,
                bookingDate,
                durationMinutes,
                exposure,
                approvalLimit,
                margin,
                label,
                archived,
                currency,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
