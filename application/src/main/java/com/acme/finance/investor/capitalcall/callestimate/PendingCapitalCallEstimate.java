package com.acme.finance.investor.capitalcall.callestimate;

import com.acme.finance.kit.text.Text;

/** A pending capital call estimate. Its code is unique within a tenant. */
public final class PendingCapitalCallEstimate {
    private String code;
    private String title;
    private final String reviewer;
    private final int bookingDate;
    private String summary;
    private PendingCapitalCallEstimateStatus status;

    public PendingCapitalCallEstimate(
            String code,
            String title,
            String reviewer,
            int bookingDate,
            String summary,
            PendingCapitalCallEstimateStatus status) {
        this.code = code;
        this.title = title;
        this.reviewer = reviewer;
        this.bookingDate = bookingDate;
        this.summary = summary;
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

    public String getReviewer() {
        return reviewer;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public PendingCapitalCallEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(PendingCapitalCallEstimateStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PendingCapitalCallEstimateStatus next) {
        switch (status) {
            case NEW -> {
                return next == PendingCapitalCallEstimateStatus.RUNNING || next == PendingCapitalCallEstimateStatus.FAILED;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == PendingCapitalCallEstimateStatus.DONE || next == PendingCapitalCallEstimateStatus.FAILED;
            }
            case DONE -> {
                return next == PendingCapitalCallEstimateStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(PendingCapitalCallEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending capital call estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "pending capital call estimate", code);
    }

    public double measuredValue() {
        return (double) bookingDate;
    }

    public PendingCapitalCallEstimate copy() {
        return new PendingCapitalCallEstimate(code, title, reviewer, bookingDate, summary, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
