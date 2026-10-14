package com.acme.finance.taxops.taxreturn.plan;

import com.acme.finance.kit.text.Text;

/** A tax return plan as the tax return team keeps it. */
public final class TaxReturnPlan {
    private final String code;
    private final String title;
    private final double cost;
    private final String phone;
    private final int tenorDays;
    private TaxReturnPlanStatus status;

    public TaxReturnPlan(
            String code,
            String title,
            double cost,
            String phone,
            int tenorDays,
            TaxReturnPlanStatus status) {
        this.code = code;
        this.title = title;
        this.cost = cost;
        this.phone = phone;
        this.tenorDays = tenorDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getCost() {
        return cost;
    }

    public String getPhone() {
        return phone;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public TaxReturnPlanStatus getStatus() {
        return status;
    }

    public void setStatus(TaxReturnPlanStatus status) {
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

    public boolean canMoveTo(TaxReturnPlanStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == TaxReturnPlanStatus.GRANTED;
            }
            case GRANTED -> {
                return next == TaxReturnPlanStatus.REVOKED || next == TaxReturnPlanStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == TaxReturnPlanStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(TaxReturnPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax return plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double effectiveTotal() {
        return Math.round((cost + (double) tenorDays) * 100.0) / 100.0;
    }

    public TaxReturnPlan copy() {
        return new TaxReturnPlan(code, title, cost, phone, tenorDays, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
