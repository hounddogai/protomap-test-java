package com.acme.finance.cashmgmt.liquidity.allocation;

import com.acme.finance.kit.text.Text;

/** One capped liquidity policy, with what the planners need to act on it. */
public final class CappedLiquidityPolicy {
    private String code;
    private String label;
    private String locale;
    private final double budget;
    private String ledgerCode;
    private int attempts;
    private final int durationMinutes;
    private final int capacity;
    private CappedLiquidityPolicyStatus status;

    public CappedLiquidityPolicy(
            String code,
            String label,
            String locale,
            double budget,
            String ledgerCode,
            int attempts,
            int durationMinutes,
            int capacity,
            CappedLiquidityPolicyStatus status) {
        this.code = code;
        this.label = label;
        this.locale = locale;
        this.budget = budget;
        this.ledgerCode = ledgerCode;
        this.attempts = attempts;
        this.durationMinutes = durationMinutes;
        this.capacity = capacity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public double getBudget() {
        return budget;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getCapacity() {
        return capacity;
    }

    public CappedLiquidityPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(CappedLiquidityPolicyStatus status) {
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

    public boolean canMoveTo(CappedLiquidityPolicyStatus next) {
        switch (status) {
            case NEW -> {
                return next == CappedLiquidityPolicyStatus.RUNNING || next == CappedLiquidityPolicyStatus.DONE;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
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
                return next == CappedLiquidityPolicyStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(CappedLiquidityPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped liquidity policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double projectedVolume() {
        return Math.round(((double) attempts - budget) * 100.0) / 100.0;
    }

    public CappedLiquidityPolicy copy() {
        return new CappedLiquidityPolicy(
                code,
                label,
                locale,
                budget,
                ledgerCode,
                attempts,
                durationMinutes,
                capacity,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
