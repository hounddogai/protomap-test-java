package com.acme.finance.spendctl.spendlimit.limitpreference;

import com.acme.finance.kit.text.Text;

/** One spend limit score, with what the planners need to act on it. */
public final class SpendLimitScore {
    private String code;
    private String name;
    private double ceiling;
    private int expiresAt;
    private final double taxRate;
    private SpendLimitScoreStatus status;

    public SpendLimitScore(
            String code,
            String name,
            double ceiling,
            int expiresAt,
            double taxRate,
            SpendLimitScoreStatus status) {
        this.code = code;
        this.name = name;
        this.ceiling = ceiling;
        this.expiresAt = expiresAt;
        this.taxRate = taxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public SpendLimitScoreStatus getStatus() {
        return status;
    }

    public void setStatus(SpendLimitScoreStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SpendLimitScoreStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == SpendLimitScoreStatus.DRAINING;
            }
            case READY -> {
                return next == SpendLimitScoreStatus.STOPPED;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SpendLimitScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("spend limit score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "spend limit score", code);
    }

    public double adjustedLoad() {
        return Math.round(((double) expiresAt - ceiling) * 100.0) / 100.0;
    }

    public SpendLimitScore copy() {
        return new SpendLimitScore(code, name, ceiling, expiresAt, taxRate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
