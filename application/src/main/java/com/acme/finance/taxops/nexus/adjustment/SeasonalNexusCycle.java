package com.acme.finance.taxops.nexus.adjustment;

import com.acme.finance.kit.text.Text;

/** One seasonal nexus cycle, with what the planners need to act on it. */
public final class SeasonalNexusCycle {
    private String code;
    private final String name;
    private int version;
    private final int windowDays;
    private final String source;
    private double interestRate;
    private final int durationMinutes;
    private SeasonalNexusCycleStatus status;

    public SeasonalNexusCycle(
            String code,
            String name,
            int version,
            int windowDays,
            String source,
            double interestRate,
            int durationMinutes,
            SeasonalNexusCycleStatus status) {
        this.code = code;
        this.name = name;
        this.version = version;
        this.windowDays = windowDays;
        this.source = source;
        this.interestRate = interestRate;
        this.durationMinutes = durationMinutes;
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

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getSource() {
        return source;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public SeasonalNexusCycleStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalNexusCycleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SeasonalNexusCycleStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == SeasonalNexusCycleStatus.SUSPENDED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == SeasonalNexusCycleStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(SeasonalNexusCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal nexus cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double netValue() {
        return Math.round((double) durationMinutes * (double) windowDays * 100.0) / 100.0;
    }

    public SeasonalNexusCycle copy() {
        return new SeasonalNexusCycle(code, name, version, windowDays, source, interestRate, durationMinutes, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
