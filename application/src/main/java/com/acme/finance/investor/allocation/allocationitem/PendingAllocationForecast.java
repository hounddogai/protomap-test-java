package com.acme.finance.investor.allocation.allocationitem;

import com.acme.finance.kit.text.Text;

/** One pending allocation forecast, with what the planners need to act on it. */
public final class PendingAllocationForecast {
    private String code;
    private String label;
    private final double rate;
    private int updatedAt;
    private int startsAt;
    private final String ledgerCode;
    private final boolean approved;
    private final double principal;
    private final String ownerId;
    private final String phone;
    private PendingAllocationForecastStatus status;

    public PendingAllocationForecast(
            String code,
            String label,
            double rate,
            int updatedAt,
            int startsAt,
            String ledgerCode,
            boolean approved,
            double principal,
            String ownerId,
            String phone,
            PendingAllocationForecastStatus status) {
        this.code = code;
        this.label = label;
        this.rate = rate;
        this.updatedAt = updatedAt;
        this.startsAt = startsAt;
        this.ledgerCode = ledgerCode;
        this.approved = approved;
        this.principal = principal;
        this.ownerId = ownerId;
        this.phone = phone;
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

    public double getRate() {
        return rate;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getPhone() {
        return phone;
    }

    public PendingAllocationForecastStatus getStatus() {
        return status;
    }

    public void setStatus(PendingAllocationForecastStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PendingAllocationForecastStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PendingAllocationForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending allocation forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double adjustedVolume() {
        return Math.round(((double) updatedAt - principal) * 100.0) / 100.0;
    }

    public PendingAllocationForecast copy() {
        return new PendingAllocationForecast(
                code,
                label,
                rate,
                updatedAt,
                startsAt,
                ledgerCode,
                approved,
                principal,
                ownerId,
                phone,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
