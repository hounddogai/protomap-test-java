package com.acme.finance.fpna.planversion.variance;

import com.acme.finance.kit.text.Text;

/** One fallback plan version variance, with what the planners need to act on it. */
public final class FallbackPlanVersionVariance {
    private final String code;
    private final String title;
    private final double rate;
    private final double amount;
    private int startsAt;
    private FallbackPlanVersionVarianceStatus status;

    public FallbackPlanVersionVariance(
            String code,
            String title,
            double rate,
            double amount,
            int startsAt,
            FallbackPlanVersionVarianceStatus status) {
        this.code = code;
        this.title = title;
        this.rate = rate;
        this.amount = amount;
        this.startsAt = startsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getRate() {
        return rate;
    }

    public double getAmount() {
        return amount;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public FallbackPlanVersionVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackPlanVersionVarianceStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FallbackPlanVersionVarianceStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == FallbackPlanVersionVarianceStatus.APPROVED;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == FallbackPlanVersionVarianceStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(FallbackPlanVersionVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback plan version variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double netVolume() {
        return Math.round((double) startsAt * rate * 100.0) / 100.0;
    }

    public FallbackPlanVersionVariance copy() {
        return new FallbackPlanVersionVariance(code, title, rate, amount, startsAt, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
