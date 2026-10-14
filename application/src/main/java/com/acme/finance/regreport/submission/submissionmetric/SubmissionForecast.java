package com.acme.finance.regreport.submission.submissionmetric;

import com.acme.finance.kit.text.Text;

/** A submission forecast. Its code is unique within a tenant. */
public final class SubmissionForecast {
    private String code;
    private final String label;
    private final int sequence;
    private final int bookingDate;
    private final String timezone;
    private int expiresAt;
    private String locale;
    private final double budget;
    private SubmissionForecastStatus status;

    public SubmissionForecast(
            String code,
            String label,
            int sequence,
            int bookingDate,
            String timezone,
            int expiresAt,
            String locale,
            double budget,
            SubmissionForecastStatus status) {
        this.code = code;
        this.label = label;
        this.sequence = sequence;
        this.bookingDate = bookingDate;
        this.timezone = timezone;
        this.expiresAt = expiresAt;
        this.locale = locale;
        this.budget = budget;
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

    public int getSequence() {
        return sequence;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public double getBudget() {
        return budget;
    }

    public SubmissionForecastStatus getStatus() {
        return status;
    }

    public void setStatus(SubmissionForecastStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SubmissionForecastStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == SubmissionForecastStatus.PENDING || next == SubmissionForecastStatus.SUSPENDED;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == SubmissionForecastStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SubmissionForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("submission forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "submission forecast", code);
    }

    public double weightedLoad() {
        return Math.round(((double) bookingDate + budget) * 100.0) / 100.0;
    }

    public SubmissionForecast copy() {
        return new SubmissionForecast(code, label, sequence, bookingDate, timezone, expiresAt, locale, budget, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
