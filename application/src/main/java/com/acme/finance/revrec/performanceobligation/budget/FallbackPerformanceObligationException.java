package com.acme.finance.revrec.performanceobligation.budget;

import com.acme.finance.kit.text.Text;

/** A fallback performance obligation exception. Its code is unique within a tenant. */
public final class FallbackPerformanceObligationException {
    private String code;
    private String name;
    private final int priority;
    private double principal;
    private double taxRate;
    private FallbackPerformanceObligationExceptionStatus status;

    public FallbackPerformanceObligationException(
            String code,
            String name,
            int priority,
            double principal,
            double taxRate,
            FallbackPerformanceObligationExceptionStatus status) {
        this.code = code;
        this.name = name;
        this.priority = priority;
        this.principal = principal;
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

    public int getPriority() {
        return priority;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public FallbackPerformanceObligationExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackPerformanceObligationExceptionStatus status) {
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

    public boolean canMoveTo(FallbackPerformanceObligationExceptionStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == FallbackPerformanceObligationExceptionStatus.REJECTED || next == FallbackPerformanceObligationExceptionStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == FallbackPerformanceObligationExceptionStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(FallbackPerformanceObligationExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback performance obligation exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "fallback performance obligation exception", code);
    }

    public double effectiveExposure() {
        return Math.round(((double) priority + taxRate) * 100.0) / 100.0;
    }

    public FallbackPerformanceObligationException copy() {
        return new FallbackPerformanceObligationException(code, name, priority, principal, taxRate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
