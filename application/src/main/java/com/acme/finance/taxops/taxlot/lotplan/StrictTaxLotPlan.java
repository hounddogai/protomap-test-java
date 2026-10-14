package com.acme.finance.taxops.taxlot.lotplan;

import com.acme.finance.kit.text.Text;

/** A strict tax lot plan. Its code is unique within a tenant. */
public final class StrictTaxLotPlan {
    private final String code;
    private String label;
    private final boolean archived;
    private double cost;
    private double taxRate;
    private final String fiscalPeriod;
    private int tenorDays;
    private String ownerId;
    private StrictTaxLotPlanStatus status;

    public StrictTaxLotPlan(
            String code,
            String label,
            boolean archived,
            double cost,
            double taxRate,
            String fiscalPeriod,
            int tenorDays,
            String ownerId,
            StrictTaxLotPlanStatus status) {
        this.code = code;
        this.label = label;
        this.archived = archived;
        this.cost = cost;
        this.taxRate = taxRate;
        this.fiscalPeriod = fiscalPeriod;
        this.tenorDays = tenorDays;
        this.ownerId = ownerId;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public StrictTaxLotPlanStatus getStatus() {
        return status;
    }

    public void setStatus(StrictTaxLotPlanStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StrictTaxLotPlanStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == StrictTaxLotPlanStatus.COMPLETED || next == StrictTaxLotPlanStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == StrictTaxLotPlanStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(StrictTaxLotPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict tax lot plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "strict tax lot plan", code);
    }

    public double effectiveValue() {
        return Math.round(cost * taxRate * 100.0) / 100.0;
    }

    public StrictTaxLotPlan copy() {
        return new StrictTaxLotPlan(code, label, archived, cost, taxRate, fiscalPeriod, tenorDays, ownerId, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
