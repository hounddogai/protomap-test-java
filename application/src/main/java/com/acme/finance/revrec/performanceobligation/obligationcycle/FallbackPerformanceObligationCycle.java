package com.acme.finance.revrec.performanceobligation.obligationcycle;

import com.acme.finance.kit.text.Text;

/** A fallback performance obligation cycle as the performance obligation team keeps it. */
public final class FallbackPerformanceObligationCycle {
    private String code;
    private final String title;
    private int capacity;
    private final double amount;
    private final double principal;
    private FallbackPerformanceObligationCycleStatus status;

    public FallbackPerformanceObligationCycle(
            String code,
            String title,
            int capacity,
            double amount,
            double principal,
            FallbackPerformanceObligationCycleStatus status) {
        this.code = code;
        this.title = title;
        this.capacity = capacity;
        this.amount = amount;
        this.principal = principal;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public double getAmount() {
        return amount;
    }

    public double getPrincipal() {
        return principal;
    }

    public FallbackPerformanceObligationCycleStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackPerformanceObligationCycleStatus status) {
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

    public boolean canMoveTo(FallbackPerformanceObligationCycleStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == FallbackPerformanceObligationCycleStatus.CLOSED;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FallbackPerformanceObligationCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback performance obligation cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "fallback performance obligation cycle", code);
    }

    public double netExposure() {
        return Math.round((principal + amount) * 100.0) / 100.0;
    }

    public FallbackPerformanceObligationCycle copy() {
        return new FallbackPerformanceObligationCycle(code, title, capacity, amount, principal, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
