package com.acme.finance.taxops.filing.cycle;

import com.acme.finance.kit.text.Text;

/** One global filing cycle, with what the planners need to act on it. */
public final class GlobalFilingCycle {
    private String code;
    private final String name;
    private double interestRate;
    private String timezone;
    private int createdAt;
    private final int attempts;
    private final double margin;
    private GlobalFilingCycleStatus status;

    public GlobalFilingCycle(
            String code,
            String name,
            double interestRate,
            String timezone,
            int createdAt,
            int attempts,
            double margin,
            GlobalFilingCycleStatus status) {
        this.code = code;
        this.name = name;
        this.interestRate = interestRate;
        this.timezone = timezone;
        this.createdAt = createdAt;
        this.attempts = attempts;
        this.margin = margin;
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

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getMargin() {
        return margin;
    }

    public GlobalFilingCycleStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalFilingCycleStatus status) {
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

    public boolean canMoveTo(GlobalFilingCycleStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == GlobalFilingCycleStatus.DRAINING || next == GlobalFilingCycleStatus.STOPPED;
            }
            case READY -> {
                return next == GlobalFilingCycleStatus.DRAINING || next == GlobalFilingCycleStatus.STOPPED;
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

    public void moveTo(GlobalFilingCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global filing cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double weightedTotal() {
        return Math.round((interestRate - (double) attempts) * 100.0) / 100.0;
    }

    public GlobalFilingCycle copy() {
        return new GlobalFilingCycle(code, name, interestRate, timezone, createdAt, attempts, margin, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
