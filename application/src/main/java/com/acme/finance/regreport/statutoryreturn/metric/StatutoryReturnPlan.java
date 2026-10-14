package com.acme.finance.regreport.statutoryreturn.metric;

import com.acme.finance.kit.text.Text;

/** A statutory return plan as the statutory return team keeps it. */
public final class StatutoryReturnPlan {
    private final String code;
    private final String label;
    private int updatedAt;
    private final String counterparty;
    private final String invoiceRef;
    private final double exposure;
    private final String title;
    private final String region;
    private final String ledgerCode;
    private final double cost;
    private StatutoryReturnPlanStatus status;

    public StatutoryReturnPlan(
            String code,
            String label,
            int updatedAt,
            String counterparty,
            String invoiceRef,
            double exposure,
            String title,
            String region,
            String ledgerCode,
            double cost,
            StatutoryReturnPlanStatus status) {
        this.code = code;
        this.label = label;
        this.updatedAt = updatedAt;
        this.counterparty = counterparty;
        this.invoiceRef = invoiceRef;
        this.exposure = exposure;
        this.title = title;
        this.region = region;
        this.ledgerCode = ledgerCode;
        this.cost = cost;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public double getExposure() {
        return exposure;
    }

    public String getTitle() {
        return title;
    }

    public String getRegion() {
        return region;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public double getCost() {
        return cost;
    }

    public StatutoryReturnPlanStatus getStatus() {
        return status;
    }

    public void setStatus(StatutoryReturnPlanStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StatutoryReturnPlanStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == StatutoryReturnPlanStatus.REVOKED || next == StatutoryReturnPlanStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(StatutoryReturnPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("statutory return plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "statutory return plan", code);
    }

    public double projectedTotal() {
        return Math.round(exposure * cost * 100.0) / 100.0;
    }

    public StatutoryReturnPlan copy() {
        return new StatutoryReturnPlan(
                code,
                label,
                updatedAt,
                counterparty,
                invoiceRef,
                exposure,
                title,
                region,
                ledgerCode,
                cost,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
