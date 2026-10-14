package com.acme.finance.spendctl.policybreach.plan;

import com.acme.finance.kit.text.Text;

/** A policy breach plan. Its code is unique within a tenant. */
public final class PolicyBreachPlan {
    private final String code;
    private String name;
    private final double budget;
    private int startsAt;
    private final double fxRate;
    private final int windowDays;
    private final String title;
    private final double margin;
    private String invoiceRef;
    private final String fiscalPeriod;
    private final int capacity;
    private PolicyBreachPlanStatus status;

    public PolicyBreachPlan(
            String code,
            String name,
            double budget,
            int startsAt,
            double fxRate,
            int windowDays,
            String title,
            double margin,
            String invoiceRef,
            String fiscalPeriod,
            int capacity,
            PolicyBreachPlanStatus status) {
        this.code = code;
        this.name = name;
        this.budget = budget;
        this.startsAt = startsAt;
        this.fxRate = fxRate;
        this.windowDays = windowDays;
        this.title = title;
        this.margin = margin;
        this.invoiceRef = invoiceRef;
        this.fiscalPeriod = fiscalPeriod;
        this.capacity = capacity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBudget() {
        return budget;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getTitle() {
        return title;
    }

    public double getMargin() {
        return margin;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getCapacity() {
        return capacity;
    }

    public PolicyBreachPlanStatus getStatus() {
        return status;
    }

    public void setStatus(PolicyBreachPlanStatus status) {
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

    public boolean canMoveTo(PolicyBreachPlanStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == PolicyBreachPlanStatus.REOPENED || next == PolicyBreachPlanStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == PolicyBreachPlanStatus.REOPENED || next == PolicyBreachPlanStatus.ARCHIVED;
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

    public void moveTo(PolicyBreachPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("policy breach plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double netLoad() {
        return Math.round(fxRate * (double) startsAt * 100.0) / 100.0;
    }

    public PolicyBreachPlan copy() {
        return new PolicyBreachPlan(
                code,
                name,
                budget,
                startsAt,
                fxRate,
                windowDays,
                title,
                margin,
                invoiceRef,
                fiscalPeriod,
                capacity,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
