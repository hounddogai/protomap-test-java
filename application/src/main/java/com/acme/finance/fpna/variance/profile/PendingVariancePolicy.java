package com.acme.finance.fpna.variance.profile;

import com.acme.finance.kit.text.Text;

/** A pending variance policy. Its code is unique within a tenant. */
public final class PendingVariancePolicy {
    private final String code;
    private final String title;
    private final double ratio;
    private final String category;
    private final double interestRate;
    private final double taxRate;
    private final int durationMinutes;
    private final int bookingDate;
    private final double rate;
    private final double score;
    private PendingVariancePolicyStatus status;

    public PendingVariancePolicy(
            String code,
            String title,
            double ratio,
            String category,
            double interestRate,
            double taxRate,
            int durationMinutes,
            int bookingDate,
            double rate,
            double score,
            PendingVariancePolicyStatus status) {
        this.code = code;
        this.title = title;
        this.ratio = ratio;
        this.category = category;
        this.interestRate = interestRate;
        this.taxRate = taxRate;
        this.durationMinutes = durationMinutes;
        this.bookingDate = bookingDate;
        this.rate = rate;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getRatio() {
        return ratio;
    }

    public String getCategory() {
        return category;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getRate() {
        return rate;
    }

    public double getScore() {
        return score;
    }

    public PendingVariancePolicyStatus getStatus() {
        return status;
    }

    public void setStatus(PendingVariancePolicyStatus status) {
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

    public boolean canMoveTo(PendingVariancePolicyStatus next) {
        switch (status) {
            case NEW -> {
                return next == PendingVariancePolicyStatus.RUNNING;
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
                return next == PendingVariancePolicyStatus.DONE || next == PendingVariancePolicyStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PendingVariancePolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending variance policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double weightedValue() {
        return Math.round(((double) durationMinutes - score) * 100.0) / 100.0;
    }

    public PendingVariancePolicy copy() {
        return new PendingVariancePolicy(
                code,
                title,
                ratio,
                category,
                interestRate,
                taxRate,
                durationMinutes,
                bookingDate,
                rate,
                score,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
