package com.acme.finance.regreport.submission.milestone;

import com.acme.finance.kit.text.Text;

/** The record of a submission template and its current status. */
public final class SubmissionTemplate {
    private String code;
    private String title;
    private final double exposure;
    private final double weight;
    private final double budget;
    private final int bookingDate;
    private final String source;
    private String timezone;
    private SubmissionTemplateStatus status;

    public SubmissionTemplate(
            String code,
            String title,
            double exposure,
            double weight,
            double budget,
            int bookingDate,
            String source,
            String timezone,
            SubmissionTemplateStatus status) {
        this.code = code;
        this.title = title;
        this.exposure = exposure;
        this.weight = weight;
        this.budget = budget;
        this.bookingDate = bookingDate;
        this.source = source;
        this.timezone = timezone;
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

    public double getExposure() {
        return exposure;
    }

    public double getWeight() {
        return weight;
    }

    public double getBudget() {
        return budget;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getSource() {
        return source;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public SubmissionTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(SubmissionTemplateStatus status) {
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

    public boolean canMoveTo(SubmissionTemplateStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == SubmissionTemplateStatus.PENDING;
            }
            case PENDING -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == SubmissionTemplateStatus.SUSPENDED;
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

    public void moveTo(SubmissionTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("submission template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "submission template", code);
    }

    public double adjustedLoad() {
        return Math.round(((double) bookingDate + budget) * 100.0) / 100.0;
    }

    public SubmissionTemplate copy() {
        return new SubmissionTemplate(code, title, exposure, weight, budget, bookingDate, source, timezone, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
