package com.acme.finance.regreport.submission.adjustment;

import com.acme.finance.kit.text.Text;

/** A submission budget. Its code is unique within a tenant. */
public final class SubmissionBudget {
    private String code;
    private String title;
    private int startsAt;
    private double margin;
    private final int valueDate;
    private int revision;
    private final int retries;
    private SubmissionBudgetStatus status;

    public SubmissionBudget(
            String code,
            String title,
            int startsAt,
            double margin,
            int valueDate,
            int revision,
            int retries,
            SubmissionBudgetStatus status) {
        this.code = code;
        this.title = title;
        this.startsAt = startsAt;
        this.margin = margin;
        this.valueDate = valueDate;
        this.revision = revision;
        this.retries = retries;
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

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public int getValueDate() {
        return valueDate;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getRetries() {
        return retries;
    }

    public SubmissionBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(SubmissionBudgetStatus status) {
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

    public boolean canMoveTo(SubmissionBudgetStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == SubmissionBudgetStatus.SUSPENDED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(SubmissionBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("submission budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "submission budget", code);
    }

    public double projectedExposure() {
        return Math.round(((double) retries + (double) revision) * 100.0) / 100.0;
    }

    public SubmissionBudget copy() {
        return new SubmissionBudget(code, title, startsAt, margin, valueDate, revision, retries, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
