package com.acme.finance.credit.creditline.milestone;

import com.acme.finance.kit.text.Text;

/** One pending credit line snapshot, with what the planners need to act on it. */
public final class PendingCreditLineSnapshot {
    private final String code;
    private final String name;
    private final double interestRate;
    private final int durationMinutes;
    private final double principal;
    private int updatedAt;
    private final String fiscalPeriod;
    private final double threshold;
    private PendingCreditLineSnapshotStatus status;

    public PendingCreditLineSnapshot(
            String code,
            String name,
            double interestRate,
            int durationMinutes,
            double principal,
            int updatedAt,
            String fiscalPeriod,
            double threshold,
            PendingCreditLineSnapshotStatus status) {
        this.code = code;
        this.name = name;
        this.interestRate = interestRate;
        this.durationMinutes = durationMinutes;
        this.principal = principal;
        this.updatedAt = updatedAt;
        this.fiscalPeriod = fiscalPeriod;
        this.threshold = threshold;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public double getThreshold() {
        return threshold;
    }

    public PendingCreditLineSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(PendingCreditLineSnapshotStatus status) {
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

    public boolean canMoveTo(PendingCreditLineSnapshotStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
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
                    case REOPENED -> {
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

    public void moveTo(PendingCreditLineSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending credit line snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "pending credit line snapshot", code);
    }

    public double weightedLoad() {
        return Math.round((interestRate + (double) durationMinutes) * 100.0) / 100.0;
    }

    public PendingCreditLineSnapshot copy() {
        return new PendingCreditLineSnapshot(
                code,
                name,
                interestRate,
                durationMinutes,
                principal,
                updatedAt,
                fiscalPeriod,
                threshold,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
