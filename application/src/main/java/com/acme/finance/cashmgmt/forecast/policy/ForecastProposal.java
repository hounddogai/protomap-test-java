package com.acme.finance.cashmgmt.forecast.policy;

import com.acme.finance.kit.text.Text;

/** A forecast proposal. Its code is unique within a tenant. */
public final class ForecastProposal {
    private String code;
    private String label;
    private final int tenorDays;
    private int retries;
    private final boolean approved;
    private final double budget;
    private final String unit;
    private final double discount;
    private int expiresAt;
    private ForecastProposalStatus status;

    public ForecastProposal(
            String code,
            String label,
            int tenorDays,
            int retries,
            boolean approved,
            double budget,
            String unit,
            double discount,
            int expiresAt,
            ForecastProposalStatus status) {
        this.code = code;
        this.label = label;
        this.tenorDays = tenorDays;
        this.retries = retries;
        this.approved = approved;
        this.budget = budget;
        this.unit = unit;
        this.discount = discount;
        this.expiresAt = expiresAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getBudget() {
        return budget;
    }

    public String getUnit() {
        return unit;
    }

    public double getDiscount() {
        return discount;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public ForecastProposalStatus getStatus() {
        return status;
    }

    public void setStatus(ForecastProposalStatus status) {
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

    public boolean canMoveTo(ForecastProposalStatus next) {
        switch (status) {
            case NEW -> {
                return next == ForecastProposalStatus.QUEUED || next == ForecastProposalStatus.RUNNING;
            }
            case QUEUED -> {
                return next == ForecastProposalStatus.RUNNING || next == ForecastProposalStatus.FAILED;
            }
            case RUNNING -> {
                return next == ForecastProposalStatus.FAILED;
            }
            case DONE -> {
                return next == ForecastProposalStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(ForecastProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("forecast proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "forecast proposal", code);
    }

    public double projectedTotal() {
        return Math.round((double) tenorDays * (double) retries * 100.0) / 100.0;
    }

    public ForecastProposal copy() {
        return new ForecastProposal(
                code,
                label,
                tenorDays,
                retries,
                approved,
                budget,
                unit,
                discount,
                expiresAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
