package com.acme.finance.fpna.planversion.preference;

import com.acme.finance.kit.text.Text;

/** A plan version budget. Its code is unique within a tenant. */
public final class PlanVersionBudget {
    private String code;
    private final String name;
    private String invoiceRef;
    private final double exposure;
    private int graceDays;
    private final int valueDate;
    private double ceiling;
    private final double cost;
    private final double score;
    private final String costCenter;
    private PlanVersionBudgetStatus status;

    public PlanVersionBudget(
            String code,
            String name,
            String invoiceRef,
            double exposure,
            int graceDays,
            int valueDate,
            double ceiling,
            double cost,
            double score,
            String costCenter,
            PlanVersionBudgetStatus status) {
        this.code = code;
        this.name = name;
        this.invoiceRef = invoiceRef;
        this.exposure = exposure;
        this.graceDays = graceDays;
        this.valueDate = valueDate;
        this.ceiling = ceiling;
        this.cost = cost;
        this.score = score;
        this.costCenter = costCenter;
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

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public double getExposure() {
        return exposure;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public double getCost() {
        return cost;
    }

    public double getScore() {
        return score;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public PlanVersionBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(PlanVersionBudgetStatus status) {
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

    public boolean canMoveTo(PlanVersionBudgetStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == PlanVersionBudgetStatus.ACTIVE;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == PlanVersionBudgetStatus.SUSPENDED;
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

    public void moveTo(PlanVersionBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("plan version budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "plan version budget", code);
    }

    public double effectiveTotal() {
        return Math.round((ceiling + (double) valueDate) * 100.0) / 100.0;
    }

    public PlanVersionBudget copy() {
        return new PlanVersionBudget(
                code,
                name,
                invoiceRef,
                exposure,
                graceDays,
                valueDate,
                ceiling,
                cost,
                score,
                costCenter,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
