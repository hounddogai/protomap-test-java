package com.acme.finance.fpna.planversion.bundle;

import com.acme.finance.kit.text.Text;

/** The record of a plan version variance and its current status. */
public final class PlanVersionVariance {
    private String code;
    private final String title;
    private final String counterparty;
    private String category;
    private final boolean approved;
    private final String unit;
    private final String invoiceRef;
    private final double amount;
    private double interestRate;
    private PlanVersionVarianceStatus status;

    public PlanVersionVariance(
            String code,
            String title,
            String counterparty,
            String category,
            boolean approved,
            String unit,
            String invoiceRef,
            double amount,
            double interestRate,
            PlanVersionVarianceStatus status) {
        this.code = code;
        this.title = title;
        this.counterparty = counterparty;
        this.category = category;
        this.approved = approved;
        this.unit = unit;
        this.invoiceRef = invoiceRef;
        this.amount = amount;
        this.interestRate = interestRate;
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

    public String getCounterparty() {
        return counterparty;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getUnit() {
        return unit;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public double getAmount() {
        return amount;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public PlanVersionVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(PlanVersionVarianceStatus status) {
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

    public boolean canMoveTo(PlanVersionVarianceStatus next) {
        switch (status) {
            case NEW -> {
                return next == PlanVersionVarianceStatus.QUEUED;
            }
            case QUEUED -> {
                return next == PlanVersionVarianceStatus.RUNNING || next == PlanVersionVarianceStatus.FAILED;
            }
            case RUNNING -> {
                return next == PlanVersionVarianceStatus.DONE || next == PlanVersionVarianceStatus.FAILED;
            }
            case DONE -> {
                return next == PlanVersionVarianceStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(PlanVersionVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("plan version variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "plan version variance", code);
    }

    public double weightedLoad() {
        return Math.round((amount + interestRate) * 100.0) / 100.0;
    }

    public PlanVersionVariance copy() {
        return new PlanVersionVariance(
                code,
                title,
                counterparty,
                category,
                approved,
                unit,
                invoiceRef,
                amount,
                interestRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
