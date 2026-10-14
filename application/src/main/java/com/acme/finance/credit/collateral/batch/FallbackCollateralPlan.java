package com.acme.finance.credit.collateral.batch;

import com.acme.finance.kit.text.Text;

/** A fallback collateral plan as the collateral team keeps it. */
public final class FallbackCollateralPlan {
    private final String code;
    private final String name;
    private final int durationMinutes;
    private final String invoiceRef;
    private final double fxRate;
    private final String timezone;
    private final int limit;
    private final double interestRate;
    private final double principal;
    private int version;
    private final double margin;
    private FallbackCollateralPlanStatus status;

    public FallbackCollateralPlan(
            String code,
            String name,
            int durationMinutes,
            String invoiceRef,
            double fxRate,
            String timezone,
            int limit,
            double interestRate,
            double principal,
            int version,
            double margin,
            FallbackCollateralPlanStatus status) {
        this.code = code;
        this.name = name;
        this.durationMinutes = durationMinutes;
        this.invoiceRef = invoiceRef;
        this.fxRate = fxRate;
        this.timezone = timezone;
        this.limit = limit;
        this.interestRate = interestRate;
        this.principal = principal;
        this.version = version;
        this.margin = margin;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getLimit() {
        return limit;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getMargin() {
        return margin;
    }

    public FallbackCollateralPlanStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackCollateralPlanStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FallbackCollateralPlanStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == FallbackCollateralPlanStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(FallbackCollateralPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback collateral plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double weightedLoad() {
        return Math.round((principal + (double) limit) * 100.0) / 100.0;
    }

    public FallbackCollateralPlan copy() {
        return new FallbackCollateralPlan(
                code,
                name,
                durationMinutes,
                invoiceRef,
                fxRate,
                timezone,
                limit,
                interestRate,
                principal,
                version,
                margin,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
