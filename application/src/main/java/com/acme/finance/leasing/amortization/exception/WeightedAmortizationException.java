package com.acme.finance.leasing.amortization.exception;

import com.acme.finance.kit.text.Text;

/** A weighted amortization exception as the amortization team keeps it. */
public final class WeightedAmortizationException {
    private final String code;
    private final String name;
    private final String phone;
    private final double budget;
    private final double exposure;
    private final boolean archived;
    private final double fxRate;
    private String ownerId;
    private final String category;
    private WeightedAmortizationExceptionStatus status;

    public WeightedAmortizationException(
            String code,
            String name,
            String phone,
            double budget,
            double exposure,
            boolean archived,
            double fxRate,
            String ownerId,
            String category,
            WeightedAmortizationExceptionStatus status) {
        this.code = code;
        this.name = name;
        this.phone = phone;
        this.budget = budget;
        this.exposure = exposure;
        this.archived = archived;
        this.fxRate = fxRate;
        this.ownerId = ownerId;
        this.category = category;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public double getBudget() {
        return budget;
    }

    public double getExposure() {
        return exposure;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public String getCategory() {
        return category;
    }

    public WeightedAmortizationExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedAmortizationExceptionStatus status) {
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

    public boolean canMoveTo(WeightedAmortizationExceptionStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == WeightedAmortizationExceptionStatus.REJECTED;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WeightedAmortizationExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted amortization exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "weighted amortization exception", code);
    }

    public double projectedValue() {
        return Math.round(exposure * budget * 100.0) / 100.0;
    }

    public WeightedAmortizationException copy() {
        return new WeightedAmortizationException(
                code,
                name,
                phone,
                budget,
                exposure,
                archived,
                fxRate,
                ownerId,
                category,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
