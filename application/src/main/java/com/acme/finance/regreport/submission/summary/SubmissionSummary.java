package com.acme.finance.regreport.submission.summary;

import com.acme.finance.kit.text.Text;

/** The record of a submission summary and its current status. */
public final class SubmissionSummary {
    private final String code;
    private final String label;
    private int graceDays;
    private final String currency;
    private int bookingDate;
    private String title;
    private double minimum;
    private final double weight;
    private final double exposure;
    private final String costCenter;
    private SubmissionSummaryStatus status;

    public SubmissionSummary(
            String code,
            String label,
            int graceDays,
            String currency,
            int bookingDate,
            String title,
            double minimum,
            double weight,
            double exposure,
            String costCenter,
            SubmissionSummaryStatus status) {
        this.code = code;
        this.label = label;
        this.graceDays = graceDays;
        this.currency = currency;
        this.bookingDate = bookingDate;
        this.title = title;
        this.minimum = minimum;
        this.weight = weight;
        this.exposure = exposure;
        this.costCenter = costCenter;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public String getCurrency() {
        return currency;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public double getWeight() {
        return weight;
    }

    public double getExposure() {
        return exposure;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public SubmissionSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(SubmissionSummaryStatus status) {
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

    public boolean canMoveTo(SubmissionSummaryStatus next) {
        switch (status) {
            case IDLE -> {
                return next == SubmissionSummaryStatus.READY;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == SubmissionSummaryStatus.DRAINING;
            }
            case DRAINING -> {
                return next == SubmissionSummaryStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(SubmissionSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("submission summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "submission summary", code);
    }

    public double adjustedLoad() {
        return Math.round(((double) graceDays + exposure) * 100.0) / 100.0;
    }

    public SubmissionSummary copy() {
        return new SubmissionSummary(
                code,
                label,
                graceDays,
                currency,
                bookingDate,
                title,
                minimum,
                weight,
                exposure,
                costCenter,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
