package com.acme.finance.spendctl.policybreach.ledger;

import com.acme.finance.kit.text.Text;

/** A policy breach metric. Its code is unique within a tenant. */
public final class PolicyBreachMetric {
    private String code;
    private String title;
    private final String entityCode;
    private final int bookingDate;
    private double ratio;
    private final double ceiling;
    private final double rate;
    private final String contactEmail;
    private PolicyBreachMetricStatus status;

    public PolicyBreachMetric(
            String code,
            String title,
            String entityCode,
            int bookingDate,
            double ratio,
            double ceiling,
            double rate,
            String contactEmail,
            PolicyBreachMetricStatus status) {
        this.code = code;
        this.title = title;
        this.entityCode = entityCode;
        this.bookingDate = bookingDate;
        this.ratio = ratio;
        this.ceiling = ceiling;
        this.rate = rate;
        this.contactEmail = contactEmail;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getRate() {
        return rate;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public PolicyBreachMetricStatus getStatus() {
        return status;
    }

    public void setStatus(PolicyBreachMetricStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PolicyBreachMetricStatus next) {
        switch (status) {
            case OPEN -> {
                return next == PolicyBreachMetricStatus.RESOLVED || next == PolicyBreachMetricStatus.REOPENED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == PolicyBreachMetricStatus.REOPENED;
            }
            case REOPENED -> {
                return next == PolicyBreachMetricStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(PolicyBreachMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("policy breach metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "policy breach metric", code);
    }

    public double netExposure() {
        return Math.round((rate - ratio) * 100.0) / 100.0;
    }

    public PolicyBreachMetric copy() {
        return new PolicyBreachMetric(code, title, entityCode, bookingDate, ratio, ceiling, rate, contactEmail, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
