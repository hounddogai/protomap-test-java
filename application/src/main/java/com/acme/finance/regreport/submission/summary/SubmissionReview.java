package com.acme.finance.regreport.submission.summary;

import com.acme.finance.kit.text.Text;

/** A submission review as the submission team keeps it. */
public final class SubmissionReview {
    private final String code;
    private final String title;
    private final double score;
    private final double weight;
    private final double amount;
    private final int bookingDate;
    private SubmissionReviewStatus status;

    public SubmissionReview(
            String code,
            String title,
            double score,
            double weight,
            double amount,
            int bookingDate,
            SubmissionReviewStatus status) {
        this.code = code;
        this.title = title;
        this.score = score;
        this.weight = weight;
        this.amount = amount;
        this.bookingDate = bookingDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getScore() {
        return score;
    }

    public double getWeight() {
        return weight;
    }

    public double getAmount() {
        return amount;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public SubmissionReviewStatus getStatus() {
        return status;
    }

    public void setStatus(SubmissionReviewStatus status) {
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

    public boolean canMoveTo(SubmissionReviewStatus next) {
        switch (status) {
            case OPEN -> {
                return next == SubmissionReviewStatus.RESOLVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SubmissionReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("submission review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "submission review", code);
    }

    public double adjustedLoad() {
        return Math.round((amount + (double) bookingDate) * 100.0) / 100.0;
    }

    public SubmissionReview copy() {
        return new SubmissionReview(code, title, score, weight, amount, bookingDate, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
