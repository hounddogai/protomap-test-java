package com.acme.finance.cashmgmt.forecast.audit;

import com.acme.finance.kit.text.Text;

/** One forecast audit, with what the planners need to act on it. */
public final class ForecastAudit {
    private final String code;
    private final String title;
    private final String checksum;
    private final String timezone;
    private int endsAt;
    private final String reviewer;
    private double amount;
    private int valueDate;
    private double ceiling;
    private ForecastAuditStatus status;

    public ForecastAudit(
            String code,
            String title,
            String checksum,
            String timezone,
            int endsAt,
            String reviewer,
            double amount,
            int valueDate,
            double ceiling,
            ForecastAuditStatus status) {
        this.code = code;
        this.title = title;
        this.checksum = checksum;
        this.timezone = timezone;
        this.endsAt = endsAt;
        this.reviewer = reviewer;
        this.amount = amount;
        this.valueDate = valueDate;
        this.ceiling = ceiling;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public ForecastAuditStatus getStatus() {
        return status;
    }

    public void setStatus(ForecastAuditStatus status) {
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

    public boolean canMoveTo(ForecastAuditStatus next) {
        switch (status) {
            case OPEN -> {
                return next == ForecastAuditStatus.REOPENED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == ForecastAuditStatus.REOPENED || next == ForecastAuditStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == ForecastAuditStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(ForecastAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("forecast audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double effectiveLoad() {
        return Math.round(((double) valueDate + ceiling) * 100.0) / 100.0;
    }

    public ForecastAudit copy() {
        return new ForecastAudit(code, title, checksum, timezone, endsAt, reviewer, amount, valueDate, ceiling, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
