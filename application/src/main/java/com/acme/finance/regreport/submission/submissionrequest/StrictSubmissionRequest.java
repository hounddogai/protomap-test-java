package com.acme.finance.regreport.submission.submissionrequest;

import com.acme.finance.kit.text.Text;

/** The record of a strict submission request and its current status. */
public final class StrictSubmissionRequest {
    private final String code;
    private final String name;
    private final int retries;
    private final int tenorDays;
    private final String reviewer;
    private final int graceDays;
    private int endsAt;
    private final double minimum;
    private final boolean active;
    private StrictSubmissionRequestStatus status;

    public StrictSubmissionRequest(
            String code,
            String name,
            int retries,
            int tenorDays,
            String reviewer,
            int graceDays,
            int endsAt,
            double minimum,
            boolean active,
            StrictSubmissionRequestStatus status) {
        this.code = code;
        this.name = name;
        this.retries = retries;
        this.tenorDays = tenorDays;
        this.reviewer = reviewer;
        this.graceDays = graceDays;
        this.endsAt = endsAt;
        this.minimum = minimum;
        this.active = active;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getRetries() {
        return retries;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getMinimum() {
        return minimum;
    }

    public boolean isActive() {
        return active;
    }

    public StrictSubmissionRequestStatus getStatus() {
        return status;
    }

    public void setStatus(StrictSubmissionRequestStatus status) {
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

    public boolean canMoveTo(StrictSubmissionRequestStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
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
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == StrictSubmissionRequestStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(StrictSubmissionRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict submission request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "strict submission request", code);
    }

    public double adjustedExposure() {
        return Math.round(((double) tenorDays - (double) retries) * 100.0) / 100.0;
    }

    public StrictSubmissionRequest copy() {
        return new StrictSubmissionRequest(
                code,
                name,
                retries,
                tenorDays,
                reviewer,
                graceDays,
                endsAt,
                minimum,
                active,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
