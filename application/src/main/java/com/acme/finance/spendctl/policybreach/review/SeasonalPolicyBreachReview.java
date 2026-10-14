package com.acme.finance.spendctl.policybreach.review;

import com.acme.finance.kit.text.Text;

/** One seasonal policy breach review, with what the planners need to act on it. */
public final class SeasonalPolicyBreachReview {
    private final String code;
    private String title;
    private final String name;
    private final String reviewer;
    private final int graceDays;
    private SeasonalPolicyBreachReviewStatus status;

    public SeasonalPolicyBreachReview(
            String code,
            String title,
            String name,
            String reviewer,
            int graceDays,
            SeasonalPolicyBreachReviewStatus status) {
        this.code = code;
        this.title = title;
        this.name = name;
        this.reviewer = reviewer;
        this.graceDays = graceDays;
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

    public String getName() {
        return name;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public SeasonalPolicyBreachReviewStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalPolicyBreachReviewStatus status) {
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

    public boolean canMoveTo(SeasonalPolicyBreachReviewStatus next) {
        switch (status) {
            case NEW -> {
                return next == SeasonalPolicyBreachReviewStatus.QUEUED || next == SeasonalPolicyBreachReviewStatus.DONE;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == SeasonalPolicyBreachReviewStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(SeasonalPolicyBreachReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal policy breach review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "seasonal policy breach review", code);
    }

    public double measuredValue() {
        return (double) graceDays;
    }

    public SeasonalPolicyBreachReview copy() {
        return new SeasonalPolicyBreachReview(code, title, name, reviewer, graceDays, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
