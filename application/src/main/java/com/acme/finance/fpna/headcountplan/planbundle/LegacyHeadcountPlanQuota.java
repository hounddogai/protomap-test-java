package com.acme.finance.fpna.headcountplan.planbundle;

import com.acme.finance.kit.text.Text;

/** One legacy headcount plan quota, with what the planners need to act on it. */
public final class LegacyHeadcountPlanQuota {
    private final String code;
    private final String name;
    private double cost;
    private final double fxRate;
    private final double margin;
    private String currency;
    private final int durationMinutes;
    private final boolean archived;
    private final double interestRate;
    private int updatedAt;
    private String invoiceRef;
    private LegacyHeadcountPlanQuotaStatus status;

    public LegacyHeadcountPlanQuota(
            String code,
            String name,
            double cost,
            double fxRate,
            double margin,
            String currency,
            int durationMinutes,
            boolean archived,
            double interestRate,
            int updatedAt,
            String invoiceRef,
            LegacyHeadcountPlanQuotaStatus status) {
        this.code = code;
        this.name = name;
        this.cost = cost;
        this.fxRate = fxRate;
        this.margin = margin;
        this.currency = currency;
        this.durationMinutes = durationMinutes;
        this.archived = archived;
        this.interestRate = interestRate;
        this.updatedAt = updatedAt;
        this.invoiceRef = invoiceRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public double getFxRate() {
        return fxRate;
    }

    public double getMargin() {
        return margin;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public LegacyHeadcountPlanQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyHeadcountPlanQuotaStatus status) {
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

    public boolean canMoveTo(LegacyHeadcountPlanQuotaStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == LegacyHeadcountPlanQuotaStatus.FAILED;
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

    public void moveTo(LegacyHeadcountPlanQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy headcount plan quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "legacy headcount plan quota", code);
    }

    public double projectedTotal() {
        return Math.round(((double) updatedAt - margin) * 100.0) / 100.0;
    }

    public LegacyHeadcountPlanQuota copy() {
        return new LegacyHeadcountPlanQuota(
                code,
                name,
                cost,
                fxRate,
                margin,
                currency,
                durationMinutes,
                archived,
                interestRate,
                updatedAt,
                invoiceRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
