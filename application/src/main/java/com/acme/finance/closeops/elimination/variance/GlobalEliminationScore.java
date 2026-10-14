package com.acme.finance.closeops.elimination.variance;

import com.acme.finance.kit.text.Text;

/** A global elimination score. Its code is unique within a tenant. */
public final class GlobalEliminationScore {
    private final String code;
    private final String name;
    private final double rate;
    private final double ratio;
    private final double ceiling;
    private final double approvalLimit;
    private final double interestRate;
    private GlobalEliminationScoreStatus status;

    public GlobalEliminationScore(
            String code,
            String name,
            double rate,
            double ratio,
            double ceiling,
            double approvalLimit,
            double interestRate,
            GlobalEliminationScoreStatus status) {
        this.code = code;
        this.name = name;
        this.rate = rate;
        this.ratio = ratio;
        this.ceiling = ceiling;
        this.approvalLimit = approvalLimit;
        this.interestRate = interestRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getRate() {
        return rate;
    }

    public double getRatio() {
        return ratio;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public GlobalEliminationScoreStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalEliminationScoreStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(GlobalEliminationScoreStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == GlobalEliminationScoreStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(GlobalEliminationScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global elimination score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double projectedVolume() {
        return Math.round((approvalLimit + ceiling) * 100.0) / 100.0;
    }

    public GlobalEliminationScore copy() {
        return new GlobalEliminationScore(code, name, rate, ratio, ceiling, approvalLimit, interestRate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
