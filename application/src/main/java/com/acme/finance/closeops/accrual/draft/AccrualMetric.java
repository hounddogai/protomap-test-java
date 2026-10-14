package com.acme.finance.closeops.accrual.draft;

import com.acme.finance.kit.text.Text;

/** One accrual metric, with what the planners need to act on it. */
public final class AccrualMetric {
    private final String code;
    private final String title;
    private final String counterparty;
    private int expiresAt;
    private final String region;
    private final int attempts;
    private final double interestRate;
    private final double ratio;
    private int revision;
    private final boolean pinned;
    private AccrualMetricStatus status;

    public AccrualMetric(
            String code,
            String title,
            String counterparty,
            int expiresAt,
            String region,
            int attempts,
            double interestRate,
            double ratio,
            int revision,
            boolean pinned,
            AccrualMetricStatus status) {
        this.code = code;
        this.title = title;
        this.counterparty = counterparty;
        this.expiresAt = expiresAt;
        this.region = region;
        this.attempts = attempts;
        this.interestRate = interestRate;
        this.ratio = ratio;
        this.revision = revision;
        this.pinned = pinned;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getRegion() {
        return region;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getRatio() {
        return ratio;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public boolean isPinned() {
        return pinned;
    }

    public AccrualMetricStatus getStatus() {
        return status;
    }

    public void setStatus(AccrualMetricStatus status) {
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

    public boolean canMoveTo(AccrualMetricStatus next) {
        switch (status) {
            case NEW -> {
                return next == AccrualMetricStatus.RUNNING || next == AccrualMetricStatus.FAILED;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(AccrualMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("accrual metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double netValue() {
        return Math.round(((double) revision + (double) attempts) * 100.0) / 100.0;
    }

    public AccrualMetric copy() {
        return new AccrualMetric(
                code,
                title,
                counterparty,
                expiresAt,
                region,
                attempts,
                interestRate,
                ratio,
                revision,
                pinned,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
