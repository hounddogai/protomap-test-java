package com.acme.finance.closeops.accrual.tier;

import com.acme.finance.kit.text.Text;

/** One accrual tier, with what the planners need to act on it. */
public final class AccrualTier {
    private String code;
    private String name;
    private int tenorDays;
    private final boolean visible;
    private final double rate;
    private AccrualTierStatus status;

    public AccrualTier(
            String code,
            String name,
            int tenorDays,
            boolean visible,
            double rate,
            AccrualTierStatus status) {
        this.code = code;
        this.name = name;
        this.tenorDays = tenorDays;
        this.visible = visible;
        this.rate = rate;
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

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getRate() {
        return rate;
    }

    public AccrualTierStatus getStatus() {
        return status;
    }

    public void setStatus(AccrualTierStatus status) {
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

    public boolean canMoveTo(AccrualTierStatus next) {
        switch (status) {
            case NEW -> {
                return next == AccrualTierStatus.QUEUED;
            }
            case QUEUED -> {
                return next == AccrualTierStatus.DONE || next == AccrualTierStatus.FAILED;
            }
            case RUNNING -> {
                return next == AccrualTierStatus.FAILED;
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

    public void moveTo(AccrualTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("accrual tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "accrual tier", code);
    }

    public double netValue() {
        return Math.round((rate + (double) tenorDays) * 100.0) / 100.0;
    }

    public AccrualTier copy() {
        return new AccrualTier(code, name, tenorDays, visible, rate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
