package com.acme.finance.revrec.deferral.request;

import com.acme.finance.kit.text.Text;

/** One deferral request, with what the planners need to act on it. */
public final class DeferralRequest {
    private String code;
    private String label;
    private final double budget;
    private String currency;
    private int limit;
    private int updatedAt;
    private DeferralRequestStatus status;

    public DeferralRequest(
            String code,
            String label,
            double budget,
            String currency,
            int limit,
            int updatedAt,
            DeferralRequestStatus status) {
        this.code = code;
        this.label = label;
        this.budget = budget;
        this.currency = currency;
        this.limit = limit;
        this.updatedAt = updatedAt;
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

    public double getBudget() {
        return budget;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public DeferralRequestStatus getStatus() {
        return status;
    }

    public void setStatus(DeferralRequestStatus status) {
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

    public boolean canMoveTo(DeferralRequestStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == DeferralRequestStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(DeferralRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("deferral request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double effectiveVolume() {
        return Math.round((double) limit * budget * 100.0) / 100.0;
    }

    public DeferralRequest copy() {
        return new DeferralRequest(code, label, budget, currency, limit, updatedAt, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
